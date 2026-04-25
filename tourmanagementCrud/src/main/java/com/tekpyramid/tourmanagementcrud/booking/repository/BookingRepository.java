package com.tekpyramid.tourmanagementcrud.booking.repository;

import com.tekpyramid.tourmanagementcrud.booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking,Long> {
}
