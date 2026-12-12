package com.coldchain.storage.platform.u201621873.storage.interfaces.rest;

import com.coldchain.storage.platform.u201621873.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.coldchain.storage.platform.u201621873.storage.application.commandservices.StorageBookingCommandService;
import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources.CreateStorageBookingResource;
import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.resources.StorageBookingResource;
import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.transform.CreateStorageBookingCommandFromResourceAssembler;
import com.coldchain.storage.platform.u201621873.storage.interfaces.rest.transform.StorageBookingResourceFromEntityAssembler;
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
 * Endpoint to register storage bookings.
 *
 * @author Student Full Name
 */
@RestController
@RequestMapping(value = "/api/v1/storage-bookings", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
@Tag(name = "Storage Bookings", description = "Storage capacity bookings")
public class StorageBookingsController {

    private final StorageBookingCommandService storageBookingCommandService;

    /**
     * @param resource booking data
     * @return 201 with the booking, or a localized error
     */
    @PostMapping
    @Operation(summary = "Register a storage booking", description = "Commits capacity and the reception point of a cold room.")
    @ApiResponse(responseCode = "201", description = "Booking registered",
            content = @Content(schema = @Schema(implementation = StorageBookingResource.class)))
    @ApiResponse(responseCode = "400", description = "Invalid data",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "404", description = "Cold room not found",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "409", description = "Cold room unavailable or concurrent update",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "422", description = "Unit mismatch or insufficient capacity",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    public ResponseEntity<?> createStorageBooking(@Valid @RequestBody CreateStorageBookingResource resource) {
        var command = CreateStorageBookingCommandFromResourceAssembler.toCommandFromResource(resource);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                storageBookingCommandService.handle(command),
                StorageBookingResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED);
    }
}
