package com.rapido.app.service;

import com.rapido.app.dto.RideRequest;
import com.rapido.app.dto.RideResponse;
import com.rapido.app.entity.Driver;
import com.rapido.app.entity.Ride;
import com.rapido.app.entity.User;
import com.rapido.app.enums.RideStatus;
import com.rapido.app.repository.DriverRepository;
import com.rapido.app.repository.RideRepository;
import com.rapido.app.repository.UserRepository;
import com.rapido.app.util.DistanceCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RideService {
    private final RideRepository rideRepository;
    private final DriverRepository driverRepository;
    private final UserRepository userRepository;

    public RideResponse requestRide(String riderEmail, RideRequest req) {
        User rider = userRepository.findByEmail(riderEmail).orElseThrow();

        Optional<Driver> nearest = driverRepository.findByAvailableTrue().stream()
                .min(Comparator.comparingDouble(d -> DistanceCalculator.distanceKm(
                        req.getPickupLat(), req.getPickupLng(), d.getLatitude(), d.getLongitude())));

        Driver assigned = nearest.orElseThrow(() -> new IllegalStateException("No drivers available"));
        assigned.setAvailable(false);
        driverRepository.save(assigned);

        Ride ride = Ride.builder()
                .rider(rider)
                .driver(assigned)
                .pickupLat(req.getPickupLat())
                .pickupLng(req.getPickupLng())
                .dropLat(req.getDropLat())
                .dropLng(req.getDropLng())
                .status(RideStatus.REQUESTED)
                .createdAt(LocalDateTime.now())
                .build();
        rideRepository.save(ride);

        RideResponse res = new RideResponse();
        res.setRideId(ride.getId());
        res.setStatus(ride.getStatus().name());
        res.setDriverId(assigned.getId());
        res.setDriverName(assigned.getUser().getName());
        res.setDriverLat(assigned.getLatitude());
        res.setDriverLng(assigned.getLongitude());
        return res;
    }

    public Ride updateStatus(Long rideId, RideStatus newStatus) {
        Ride r = rideRepository.findById(rideId).orElseThrow();
        if (newStatus == RideStatus.ACCEPTED) r.setAcceptedAt(LocalDateTime.now());
        if (newStatus == RideStatus.ONGOING) r.setStartedAt(LocalDateTime.now());
        if (newStatus == RideStatus.COMPLETED) {
            r.setCompletedAt(LocalDateTime.now());
            // Free up driver
            if (r.getDriver() != null) {
                r.getDriver().setAvailable(true);
                driverRepository.save(r.getDriver());
            }
        }
        if (newStatus == RideStatus.CANCELLED) {
            if (r.getDriver() != null) {
                r.getDriver().setAvailable(true);
                driverRepository.save(r.getDriver());
            }
        }
        r.setStatus(newStatus);
        return rideRepository.save(r);
    }
}
