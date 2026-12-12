package com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest;

import com.agroflow.irrigation.platform.u201621873.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.agroflow.irrigation.platform.u201621873.irrigation.application.commandservices.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources.CreateSupplyOrderResource;
import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources.SupplyOrderResource;
import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.transform.CreateSupplyOrderCommandFromResourceAssembler;
import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.transform.SupplyOrderResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoint to register supply orders.
 *
 * @author Student Full Name
 */
@RestController
@RequestMapping(value = "/api/v1/supply-orders", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
@Tag(name = "Supply Orders", description = "Water supply orders")
public class SupplyOrdersController {

    private final SupplyOrderCommandService supplyOrderCommandService;

    /**
     * @param resource order data
     * @return 201 with the order, or a localized error
     */
    @PostMapping
    @Operation(summary = "Register a supply order", description = "Commits volume and the reception point of a water station.")
    @ApiResponse(responseCode = "201", description = "Order registered",
            content = @Content(schema = @Schema(implementation = SupplyOrderResource.class)))
    @ApiResponse(responseCode = "400", description = "Invalid data",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "404", description = "Water station not found",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "409", description = "Water station unavailable or concurrent update",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "422", description = "Unit mismatch or insufficient volume",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    public ResponseEntity<?> createSupplyOrder(@Valid @RequestBody CreateSupplyOrderResource resource) {
        var command = CreateSupplyOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                supplyOrderCommandService.handle(command),
                SupplyOrderResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED);
    }
}
