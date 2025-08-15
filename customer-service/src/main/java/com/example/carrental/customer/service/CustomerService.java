package com.example.carrental.customer.service;

import com.example.carrental.customer.model.Customer;
import com.example.carrental.customer.model.CustomerStatus;
import com.example.carrental.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CustomerService {
    
    private final CustomerRepository customerRepository;
    
    @Autowired
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    
    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }
    
    public Optional<Customer> getCustomerByEmail(String email) {
        return customerRepository.findByEmail(email);
    }
    
    public Optional<Customer> getCustomerByDriverLicense(String driverLicense) {
        return customerRepository.findByDriverLicense(driverLicense);
    }
    
    public List<Customer> getCustomersByStatus(CustomerStatus status) {
        return customerRepository.findByStatus(status);
    }
    
    public List<Customer> getCustomersByCity(String city) {
        return customerRepository.findByCity(city);
    }
    
    public List<Customer> getCustomersByState(String state) {
        return customerRepository.findByState(state);
    }
    
    public List<Customer> searchCustomersByName(String name) {
        return customerRepository.findByNameContaining(name);
    }
    
    public List<Customer> searchCustomersByPhone(String phone) {
        return customerRepository.findByPhoneNumberContaining(phone);
    }
    
    public Customer createCustomer(Customer customer) {
        if (customerRepository.existsByEmail(customer.getEmail())) {
            throw new IllegalArgumentException("Customer with email " + customer.getEmail() + " already exists");
        }
        
        if (customer.getDriverLicense() != null && customerRepository.existsByDriverLicense(customer.getDriverLicense())) {
            throw new IllegalArgumentException("Customer with driver license " + customer.getDriverLicense() + " already exists");
        }
        
        return customerRepository.save(customer);
    }
    
    public Customer updateCustomer(Long id, Customer customerDetails) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found with id: " + id));
        
        // Check if email is being changed and if it already exists
        if (!customer.getEmail().equals(customerDetails.getEmail()) && 
            customerRepository.existsByEmail(customerDetails.getEmail())) {
            throw new IllegalArgumentException("Email " + customerDetails.getEmail() + " already exists");
        }
        
        // Check if driver license is being changed and if it already exists
        if (customerDetails.getDriverLicense() != null && 
            !customerDetails.getDriverLicense().equals(customer.getDriverLicense()) && 
            customerRepository.existsByDriverLicense(customerDetails.getDriverLicense())) {
            throw new IllegalArgumentException("Driver license " + customerDetails.getDriverLicense() + " already exists");
        }
        
        customer.setFirstName(customerDetails.getFirstName());
        customer.setLastName(customerDetails.getLastName());
        customer.setEmail(customerDetails.getEmail());
        customer.setPhoneNumber(customerDetails.getPhoneNumber());
        customer.setAddress(customerDetails.getAddress());
        customer.setCity(customerDetails.getCity());
        customer.setState(customerDetails.getState());
        customer.setZipCode(customerDetails.getZipCode());
        customer.setCountry(customerDetails.getCountry());
        customer.setDateOfBirth(customerDetails.getDateOfBirth());
        customer.setDriverLicense(customerDetails.getDriverLicense());
        
        return customerRepository.save(customer);
    }
    
    public Customer updateCustomerStatus(Long id, CustomerStatus status) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found with id: " + id));
        
        customer.setStatus(status);
        return customerRepository.save(customer);
    }
    
    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new IllegalArgumentException("Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }
    
    public boolean isCustomerActive(Long id) {
        return customerRepository.findById(id)
                .map(customer -> customer.getStatus() == CustomerStatus.ACTIVE)
                .orElse(false);
    }
} 