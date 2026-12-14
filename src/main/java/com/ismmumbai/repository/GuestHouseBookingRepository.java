package com.ismmumbai.repository;

import com.ismmumbai.entity.GuestHouseBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuestHouseBookingRepository extends JpaRepository<GuestHouseBooking, Long> {
    List<GuestHouseBooking> findAllByOrderByCreatedAtDesc();
    long countByStatus(String status);
}
