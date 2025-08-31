package com.fyr.fyrmotorcyclerentals.service;

import com.fyr.fyrmotorcyclerentals.dao.BookingRepository;
import com.fyr.fyrmotorcyclerentals.dao.CustomerRepository;
import com.fyr.fyrmotorcyclerentals.dao.MotorcycleRepository;
import com.fyr.fyrmotorcyclerentals.entities.McBooking;
import com.fyr.fyrmotorcyclerentals.entities.Customer;
import com.fyr.fyrmotorcyclerentals.entities.Motorcycle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerServiceRepository {

    private MotorcycleRepository motorcycleRepository;
    private BookingRepository bookingRepository;
    private CustomerRepository customerRepository;

    @Autowired
    public CustomerServiceImpl (MotorcycleRepository mcr, BookingRepository bookingRepository, CustomerRepository customerRepository){
        this.motorcycleRepository = mcr;
        this.bookingRepository = bookingRepository;
        this.customerRepository = customerRepository;
    }
    @Override
    public List<Motorcycle> findAllAvailableMcs() {
        return motorcycleRepository.findMotorcyclesByRentedIsFalse();

    }

    @Override
    public List<McBooking> findAllBookingsByBikeId(int id, LocalDate tomorrow) {
        List<McBooking> list = bookingRepository.findBookingsByMc_IdAndStartDateIsBefore(id, tomorrow);
        return list;
    }

    @Override
    public McBooking save(McBooking mcBooking){
        return bookingRepository.save(mcBooking);
    }

    @Override
    public Optional<McBooking> findBookingById(int id){
        return bookingRepository.findById(id);
    }

    @Override
    public List<McBooking> findAllByCustomerId(int id){
        return bookingRepository.findAllBookingsByCustomerId(id);
    }


    @Override
    public Optional<Customer> findCustomerByEmail(String email) {
        return customerRepository.findCustomerByEmail(email);
    }

    @Override
    public Motorcycle findMotorcycleById(int id) {
        return motorcycleRepository.findMotorcycleById(id);
    }

    @Override
    public void saveMc(Motorcycle mc) {
        motorcycleRepository.save(mc);
    }
}
