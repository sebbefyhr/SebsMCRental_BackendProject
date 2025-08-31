package com.fyr.fyrmotorcyclerentals.dao;

import com.fyr.fyrmotorcyclerentals.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    Optional<Customer> findCustomerByEmail(String email);
    String deleteById(int id);

}
