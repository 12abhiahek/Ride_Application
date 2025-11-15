package com.rapido.app.controller;

import com.rapido.app.dto.RideRequest;
import com.rapido.app.dto.RideResponse;
import com.rapido.app.entity.Ride;
import com.rapido.app.enums.RideStatus;
import com.rapido.app.service.RideService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rides")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/book")
    public ResponseEntity<RideResponse> book(Authentication auth, @Valid @RequestBody RideRequest req) {
        return ResponseEntity.ok(rideService.requestRide(auth.getName(), req));
    }

    @PreAuthorize("hasAnyRole('DRIVER','ADMIN')")
    @PostMapping("/{rideId}/accept")
    public ResponseEntity<Ride> accept(@PathVariable Long rideId) {
        return ResponseEntity.ok(rideService.updateStatus(rideId, RideStatus.ACCEPTED));
    }

    @PreAuthorize("hasAnyRole('DRIVER','ADMIN')")
    @PostMapping("/{rideId}/start")
    public ResponseEntity<Ride> start(@PathVariable Long rideId) {
        return ResponseEntity.ok(rideService.updateStatus(rideId, RideStatus.ONGOING));
    }

    @PreAuthorize("hasAnyRole('DRIVER','ADMIN')")
    @PostMapping("/{rideId}/complete")
    public ResponseEntity<Ride> complete(@PathVariable Long rideId) {
        return ResponseEntity.ok(rideService.updateStatus(rideId, RideStatus.COMPLETED));
    }

    @PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
    @PostMapping("/{rideId}/cancel")
    public ResponseEntity<Ride> cancel(@PathVariable Long rideId) {
        return ResponseEntity.ok(rideService.updateStatus(rideId, RideStatus.CANCELLED));
    }
}
