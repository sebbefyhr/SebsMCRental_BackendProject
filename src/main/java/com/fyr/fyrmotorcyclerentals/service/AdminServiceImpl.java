package com.fyr.fyrmotorcyclerentals.service;

import com.fyr.fyrmotorcyclerentals.dao.BookingRepository;
import com.fyr.fyrmotorcyclerentals.dao.CustomerRepository;
import com.fyr.fyrmotorcyclerentals.dao.MotorcycleRepository;
import com.fyr.fyrmotorcyclerentals.entities.McBooking;
import com.fyr.fyrmotorcyclerentals.entities.Customer;
import com.fyr.fyrmotorcyclerentals.entities.Motorcycle;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminServiceRepository{

    private CustomerRepository customerRepository;
    private MotorcycleRepository motorcycleRepository;
    private BookingRepository bookingRepository;

    @Autowired
    public AdminServiceImpl(CustomerRepository customerRepository, MotorcycleRepository motorcycleRepository, BookingRepository bookingRepository) {
        this.customerRepository = customerRepository;
        this.motorcycleRepository = motorcycleRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    @Override
    @Transactional
    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Optional<Customer> findCustomerById(int id) {
        return customerRepository.findById(id);
    }

    @Override
    @Transactional
    public String deleteCustomerById(int id) {
        customerRepository.deleteById(id);
        return "Customer has been deleted from the databse";
    }

    @Override
    @Transactional
    public Motorcycle save(Motorcycle mc){
        return motorcycleRepository.save(mc);
    }

    @Override
    public List<Motorcycle> getAllBikes() {
        return motorcycleRepository.findAll();
    }

    @Override
    public Optional<Motorcycle> findBikeById(int id) {
        return motorcycleRepository.findById(id);
    }

    @Override
    public Optional<McBooking> findBookingById(int id) {
        return bookingRepository.findById(id);
    }

    @Override
    public String deleteBookingById(int id) {
        bookingRepository.deleteById(id);
        return "Reservationen har tagits bort";
    }

    @Override
    public McBooking findById(int id) {
        return bookingRepository.findBookingById(id);
    }
}
