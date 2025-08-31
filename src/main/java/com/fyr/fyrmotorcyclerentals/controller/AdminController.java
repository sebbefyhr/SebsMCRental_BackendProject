package com.fyr.fyrmotorcyclerentals.controller;


import com.fyr.fyrmotorcyclerentals.entities.McBooking;
import com.fyr.fyrmotorcyclerentals.entities.Customer;
import com.fyr.fyrmotorcyclerentals.entities.Motorcycle;
import com.fyr.fyrmotorcyclerentals.exceptions.McBookingNotFoundException;
import com.fyr.fyrmotorcyclerentals.exceptions.McCustomerNotFoundException;
import com.fyr.fyrmotorcyclerentals.exceptions.MotorcycleNotFoundException;
import com.fyr.fyrmotorcyclerentals.service.AdminServiceRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/v1")
public class AdminController {

    private AdminServiceRepository adminServiceRepository;
    private static final Logger logger = LogManager.getLogger("myLogger");


    @Autowired
    public AdminController(AdminServiceRepository adminServiceRepository){
        this.adminServiceRepository = adminServiceRepository;

    }

    @Secured("ROLE_VIEWER")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/customers")
    public List<Customer> getAllCustomers(){
        return adminServiceRepository.getAllCustomers();
    }
//
    @PostMapping("/customers")
    public Customer addCustomer(@RequestBody Customer customer){

        customer.setId(0);
        logger.info("Admin la till ny kund: " + customer.toString());
        return adminServiceRepository.save(customer);
    }
//
    @DeleteMapping("/customers/{id}")
    public String deleteCustomer(@PathVariable int id){
        Optional<Customer> customer = adminServiceRepository.findCustomerById(id);
        if(customer.isEmpty()){
            logger.error("Kund med id: " + id + " finns inte i databasen.");
            throw new McCustomerNotFoundException("Customer with the id is not found in the database");
        }
        logger.info("Admin tog bort kund med id: " + id);
        return adminServiceRepository.deleteCustomerById(id);
    }
//
    @PutMapping("/customers/{id}")
    public Customer updateCustomer(@PathVariable int id, @RequestBody Customer customer){
        Optional<Customer> c = adminServiceRepository.findCustomerById(id);
        if(!c.isPresent()){
            logger.error("Kund med id: " + id + " finns inte i databasen.");
            throw new McCustomerNotFoundException("We cant find a customer with this id in our database");
        }
        customer.setId(id);
        logger.info("Admin uppdaterade kund: " + customer.getId() +", "  + customer.getFirstName() + " " + customer.getLastName());
        return adminServiceRepository.save(customer);
    }
//
    @PostMapping("/bike")
    public Motorcycle addMC(@RequestBody Motorcycle mc){

        mc.setId(0);
        logger.info("Admin la till en ny MC: " + mc.getBrand() + " " + mc.getModel());
        return adminServiceRepository.save(mc);
    }
//
    @DeleteMapping("/bookings/{id}")
    public String deleteBooking(@PathVariable int id){
        Optional<McBooking> booking  = adminServiceRepository.findBookingById(id);

        if(!booking.isPresent()){
            logger.error("Ingen bokning med id: " + id + " hittades i vårat system");
            throw new McBookingNotFoundException("No Booking with this reference was found, please check again.");
        }

        McBooking b = adminServiceRepository.findById(id);
        Motorcycle mc = b.getMc();
        mc.setRented(false);
        adminServiceRepository.deleteBookingById(id);

        logger.info("Admin tog bort bokning med nummer: " + b.getId());
            return "Bokningen har tagits bort.";
}
    //
    @PutMapping("/bike/{id}")
    public Motorcycle updateMC( @PathVariable int id, @RequestBody Motorcycle mc){

        Optional<Motorcycle> bike = adminServiceRepository.findBikeById(id);

        if(!bike.isPresent()){
            logger.error("Mc med id: " + id + " finns inte i databasen.");
            throw new MotorcycleNotFoundException("Bike with ID is not found");
        }

        mc.setId(id);
        logger.info("Admin uppdaterade mc: " + mc.getId() + " " + mc.getBrand() +" " + mc.getModel());
        return adminServiceRepository.save(mc);
    }
    //
    @GetMapping("/allBikes")
    public List<Motorcycle> getAllBikes(){
        return adminServiceRepository.getAllBikes();
    }



}
