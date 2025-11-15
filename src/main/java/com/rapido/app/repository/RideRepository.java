package com.rapido.app.repository;

import com.rapido.app.entity.Ride;
import com.rapido.app.enums.RideStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RideRepository extends JpaRepository<Ride, Long> {
    List<Ride> findByDriverId(Long driverId);
    List<Ride> findByRiderId(Long riderUserId);
    List<Ride> findByStatus(RideStatus status);
}
