package com.rapido.app.service;

import com.rapido.app.dto.DriverLocationUpdateRequest;
import com.rapido.app.entity.Driver;
import com.rapido.app.entity.User;
import com.rapido.app.enums.Role;
import com.rapido.app.repository.DriverRepository;
import com.rapido.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DriverService {
    private final DriverRepository driverRepository;
    private final UserRepository userRepository;

    public Driver getByUserEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        if (user.getRole() != Role.DRIVER) throw new IllegalStateException("Not a driver");
        return driverRepository.findAll().stream().filter(d -> d.getUser().getId().equals(user.getId()))
                .findFirst().orElseThrow();
    }

    public Driver updateLocation(Long driverId, DriverLocationUpdateRequest req) {
        Driver d = driverRepository.findById(driverId).orElseThrow();
        d.setLatitude(req.getLatitude());
        d.setLongitude(req.getLongitude());
        d.setAvailable(req.getAvailable());
        return driverRepository.save(d);
    }
}
