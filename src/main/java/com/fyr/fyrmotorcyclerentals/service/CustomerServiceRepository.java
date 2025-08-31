package com.fyr.fyrmotorcyclerentals.service;

import com.fyr.fyrmotorcyclerentals.entities.McBooking;
import com.fyr.fyrmotorcyclerentals.entities.Customer;
import com.fyr.fyrmotorcyclerentals.entities.Motorcycle;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


public interface CustomerServiceRepository {
    List<Motorcycle> findAllAvailableMcs();
    List<McBooking> findAllBookingsByBikeId(int id, LocalDate tomorrow);
    McBooking save(McBooking mcBooking);
    Optional<McBooking> findBookingById(int id);
    List<McBooking> findAllByCustomerId(int id);
    Optional<Customer> findCustomerByEmail(String email);
    Motorcycle findMotorcycleById(int id);

    void saveMc(Motorcycle mc);
}
