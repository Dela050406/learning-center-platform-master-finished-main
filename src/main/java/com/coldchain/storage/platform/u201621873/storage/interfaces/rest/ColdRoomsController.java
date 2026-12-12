package com.coldchain.storage.platform.u201621873.storage.interfaces.rest;

import com.coldchain.storage.platform.u201621873.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u201621873.storage.application.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources.ColdRoomResource;
import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.transform.ColdRoomResourceFromEntityAssembler;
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
 * Endpoint to query cold rooms.
 *
 * @author Student Full Name
 */
@RestController
@RequestMapping(value = "/api/v1/cold-rooms", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
@Tag(name = "Cold Rooms", description = "Cold room catalog")
public class ColdRoomsController {

    private final ColdRoomQueryService coldRoomQueryService;

    /** @return every cold room with its calculated status */
    @GetMapping
    @Operation(summary = "Get all cold rooms")
    @ApiResponse(responseCode = "200", description = "Cold rooms retrieved")
    public ResponseEntity<List<ColdRoomResource>> getAllColdRooms() {
        var resources = coldRoomQueryService.handle(new GetAllColdRoomsQuery()).stream()
                .map(ColdRoomResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
