package com.fyr.fyrmotorcyclerentals.dao;

import com.fyr.fyrmotorcyclerentals.entities.McBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<McBooking, Integer> {

    List<McBooking> findBookingsByMc_IdAndStartDateIsBefore(int id, LocalDate tomorrow);
    McBooking save(McBooking mcBooking);
    Optional<McBooking> findById(int id);
    List<McBooking> findAllByCustomerId(int id);
    McBooking findBookingById(int id);
    List<McBooking> findAllBookingsByCustomerId(int id);
}
