package com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest;

import com.agroflow.irrigation.platform.u201621873.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u201621873.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.resources.WaterStationResource;
import com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.transform.WaterStationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Endpoint to query water stations.
 *
 * @author Student Full Name
 */
@RestController
@RequestMapping(value = "/api/v1/water-stations", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
@Tag(name = "Water Stations", description = "Water station catalog")
public class WaterStationsController {

    private final WaterStationQueryService waterStationQueryService;

    /** @return every water station with its calculated status */
    @GetMapping
    @Operation(summary = "Get all water stations")
    @ApiResponse(responseCode = "200", description = "Water stations retrieved")
    public ResponseEntity<List<WaterStationResource>> getAllWaterStations() {
        var resources = waterStationQueryService.handle(new GetAllWaterStationsQuery()).stream()
                .map(WaterStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
