package com.example.carrental.vehicleavailability.repository;

import com.example.carrental.vehicleavailability.model.Vehicle;
import com.example.carrental.vehicleavailability.model.VehicleStatus;
import com.example.carrental.vehicleavailability.model.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    
    Optional<Vehicle> findByLicensePlate(String licensePlate);
    
    List<Vehicle> findByStatus(VehicleStatus status);
    
    List<Vehicle> findByType(VehicleType type);
    
    List<Vehicle> findByStatusAndType(VehicleStatus status, VehicleType type);
    
    @Query("SELECT v FROM Vehicle v WHERE v.dailyRate BETWEEN :minRate AND :maxRate AND v.status = :status")
    List<Vehicle> findByDailyRateBetweenAndStatus(@Param("minRate") BigDecimal minRate, 
                                                  @Param("maxRate") BigDecimal maxRate, 
                                                  @Param("status") VehicleStatus status);
    
    @Query("SELECT v FROM Vehicle v WHERE v.make LIKE %:make% OR v.model LIKE %:model%")
    List<Vehicle> findByMakeOrModelContaining(@Param("make") String make, @Param("model") String model);
    
    boolean existsByLicensePlate(String licensePlate);
} 