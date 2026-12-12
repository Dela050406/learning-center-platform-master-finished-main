package com.agroflow.irrigation.platform.u201621873.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.u201621873.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u201621873.shared.application.result.Result;
import com.agroflow.irrigation.platform.u201621873.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u201621873.irrigation.application.commandservices.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.exceptions.OrderRejectedException;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.model.valueobjects.OrderRejection;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u201621873.irrigation.domain.repositories.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.ConcurrencyFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

/**
 * Registers orders and their effect on the water station in a single transaction.
 *
 * @author Student Full Name
 */
@Service
@RequiredArgsConstructor
public class SupplyOrderCommandServiceImpl implements SupplyOrderCommandService {

    private final WaterStationRepository waterStationRepository;
    private final SupplyOrderRepository supplyOrderRepository;
    private final TransactionTemplate transactionTemplate;

    @Override
    public Result<SupplyOrder, ApplicationError> handle(CreateSupplyOrderCommand command) {
        // Data invariants are checked first (400), before any lookup.
        var order = new SupplyOrder(command.stationId(), command.farmCode(),
                command.requestedVolume(), command.requestedAt());
        try {
            // Catching outside the template guarantees the rollback has already happened.
            return transactionTemplate.execute(status -> {
                var result = register(order);
                if (result.isFailure()) status.setRollbackOnly();
                return result;
            });
        } catch (OrderRejectedException exception) {
            return Result.failure(toError(exception.getRejection()));
        } catch (ConcurrencyFailureException exception) {
            return Result.failure(ApplicationError.conflict("water_station", "error.water-station.concurrency"));
        }
    }

    private Result<SupplyOrder, ApplicationError> register(SupplyOrder order) {
        var waterStation = waterStationRepository.findById(order.getStationId());
        if (waterStation.isEmpty()) {
            return Result.failure(ApplicationError.notFound("water_station", order.getStationId().toString()));
        }
        var rejection = waterStation.get().findRejectionFor(order.getRequestedVolume());
        if (rejection.isPresent()) {
            return Result.failure(toError(rejection.get()));
        }
        // Saving publishes SupplyOrderCreatedEvent, which updates the station synchronously.
        return Result.success(supplyOrderRepository.save(order));
    }

    private ApplicationError toError(OrderRejection rejection) {
        return switch (rejection) {
            case STATION_UNAVAILABLE -> ApplicationError.conflict("water_station", "error.water-station.unavailable");
            case UNIT_MISMATCH -> ApplicationError.businessRuleViolation("volume-unit", "error.volume.unit-mismatch");
            case INSUFFICIENT_VOLUME -> ApplicationError.businessRuleViolation("available-volume", "error.volume.insufficient");
        };
    }
}
