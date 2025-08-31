package com.fyr.fyrmotorcyclerentals.service;

import com.fyr.fyrmotorcyclerentals.entities.McBooking;
import com.fyr.fyrmotorcyclerentals.entities.Customer;
import com.fyr.fyrmotorcyclerentals.entities.Motorcycle;

import java.util.List;
import java.util.Optional;

public interface AdminServiceRepository {
    List<Customer> getAllCustomers();
    Customer save(Customer customer);
    Optional<Customer> findCustomerById(int id);
    String deleteCustomerById(int id);
    Motorcycle save(Motorcycle motorcycle);
    List<Motorcycle> getAllBikes();
    Optional<Motorcycle> findBikeById(int id);
    Optional<McBooking> findBookingById(int id);
    String deleteBookingById(int id);
    McBooking findById(int id);



}
