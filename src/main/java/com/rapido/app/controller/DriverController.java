package com.rapido.app.controller;

import com.rapido.app.dto.DriverLocationUpdateRequest;
import com.rapido.app.entity.Driver;
import com.rapido.app.service.DriverService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/drivers")
@RequiredArgsConstructor
public class DriverController {

    private final DriverService driverService;

    @PreAuthorize("hasRole('DRIVER')")
    @PutMapping("/{driverId}/location")
    public ResponseEntity<Driver> updateLocation(@PathVariable Long driverId,
                                                 @Valid @RequestBody DriverLocationUpdateRequest req) {
        return ResponseEntity.ok(driverService.updateLocation(driverId, req));
    }
}
