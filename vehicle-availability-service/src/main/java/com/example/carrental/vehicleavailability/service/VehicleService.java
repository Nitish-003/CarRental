package com.example.carrental.vehicleavailability.service;

import com.example.carrental.vehicleavailability.model.Vehicle;
import com.example.carrental.vehicleavailability.model.VehicleStatus;
import com.example.carrental.vehicleavailability.model.VehicleType;
import com.example.carrental.vehicleavailability.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VehicleService {
    
    private final VehicleRepository vehicleRepository;
    
    @Autowired
    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }
    
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }
    
    public Optional<Vehicle> getVehicleById(Long id) {
        return vehicleRepository.findById(id);
    }
    
    public Optional<Vehicle> getVehicleByLicensePlate(String licensePlate) {
        return vehicleRepository.findByLicensePlate(licensePlate);
    }
    
    public List<Vehicle> getAvailableVehicles() {
        return vehicleRepository.findByStatus(VehicleStatus.AVAILABLE);
    }
    
    public List<Vehicle> getVehiclesByType(VehicleType type) {
        return vehicleRepository.findByType(type);
    }
    
    public List<Vehicle> getAvailableVehiclesByType(VehicleType type) {
        return vehicleRepository.findByStatusAndType(VehicleStatus.AVAILABLE, type);
    }
    
    public List<Vehicle> getVehiclesByPriceRange(BigDecimal minRate, BigDecimal maxRate) {
        return vehicleRepository.findByDailyRateBetweenAndStatus(minRate, maxRate, VehicleStatus.AVAILABLE);
    }
    
    public List<Vehicle> searchVehicles(String searchTerm) {
        return vehicleRepository.findByMakeOrModelContaining(searchTerm, searchTerm);
    }
    
    public Vehicle createVehicle(Vehicle vehicle) {
        if (vehicleRepository.existsByLicensePlate(vehicle.getLicensePlate())) {
            throw new IllegalArgumentException("Vehicle with license plate " + vehicle.getLicensePlate() + " already exists");
        }
        return vehicleRepository.save(vehicle);
    }
    
    public Vehicle updateVehicle(Long id, Vehicle vehicleDetails) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found with id: " + id));
        
        vehicle.setLicensePlate(vehicleDetails.getLicensePlate());
        vehicle.setMake(vehicleDetails.getMake());
        vehicle.setModel(vehicleDetails.getModel());
        vehicle.setYear(vehicleDetails.getYear());
        vehicle.setColor(vehicleDetails.getColor());
        vehicle.setDailyRate(vehicleDetails.getDailyRate());
        vehicle.setType(vehicleDetails.getType());
        vehicle.setStatus(vehicleDetails.getStatus());
        
        return vehicleRepository.save(vehicle);
    }
    
    public Vehicle updateVehicleStatus(Long id, VehicleStatus status) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found with id: " + id));
        
        vehicle.setStatus(status);
        return vehicleRepository.save(vehicle);
    }
    
    public void deleteVehicle(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new IllegalArgumentException("Vehicle not found with id: " + id);
        }
        vehicleRepository.deleteById(id);
    }
    
    public boolean isVehicleAvailable(Long id) {
        return vehicleRepository.findById(id)
                .map(vehicle -> vehicle.getStatus() == VehicleStatus.AVAILABLE)
                .orElse(false);
    }
} 