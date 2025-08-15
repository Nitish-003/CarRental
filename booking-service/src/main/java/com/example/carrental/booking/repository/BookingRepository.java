package com.example.carrental.booking.repository;

import com.example.carrental.booking.model.Booking;
import com.example.carrental.booking.model.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByCustomerId(Long customerId);
    
    List<Booking> findByVehicleId(Long vehicleId);
    
    List<Booking> findByStatus(BookingStatus status);
    
    List<Booking> findByCustomerIdAndStatus(Long customerId, BookingStatus status);
    
    @Query("SELECT b FROM Booking b WHERE b.vehicleId = :vehicleId AND b.status IN ('CONFIRMED', 'ACTIVE') AND " +
           "((b.startDate <= :startDate AND b.endDate >= :startDate) OR " +
           "(b.startDate <= :endDate AND b.endDate >= :endDate) OR " +
           "(b.startDate >= :startDate AND b.endDate <= :endDate))")
    List<Booking> findConflictingBookings(@Param("vehicleId") Long vehicleId, 
                                         @Param("startDate") LocalDateTime startDate, 
                                         @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT b FROM Booking b WHERE b.startDate >= :startDate AND b.startDate <= :endDate")
    List<Booking> findBookingsInDateRange(@Param("startDate") LocalDateTime startDate, 
                                         @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT b FROM Booking b WHERE b.customerId = :customerId AND b.startDate >= :startDate")
    List<Booking> findUpcomingBookingsByCustomer(@Param("customerId") Long customerId, 
                                                @Param("startDate") LocalDateTime startDate);
} 