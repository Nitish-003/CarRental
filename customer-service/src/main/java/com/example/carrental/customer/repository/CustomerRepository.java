package com.example.carrental.customer.repository;

import com.example.carrental.customer.model.Customer;
import com.example.carrental.customer.model.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    Optional<Customer> findByEmail(String email);
    
    Optional<Customer> findByDriverLicense(String driverLicense);
    
    List<Customer> findByStatus(CustomerStatus status);
    
    List<Customer> findByCity(String city);
    
    List<Customer> findByState(String state);
    
    @Query("SELECT c FROM Customer c WHERE c.firstName LIKE %:name% OR c.lastName LIKE %:name%")
    List<Customer> findByNameContaining(@Param("name") String name);
    
    @Query("SELECT c FROM Customer c WHERE c.phoneNumber LIKE %:phone%")
    List<Customer> findByPhoneNumberContaining(@Param("phone") String phone);
    
    boolean existsByEmail(String email);
    
    boolean existsByDriverLicense(String driverLicense);
} 