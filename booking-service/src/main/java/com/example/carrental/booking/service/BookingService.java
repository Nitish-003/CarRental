package com.example.carrental.booking.service;

import com.example.carrental.booking.model.Booking;
import com.example.carrental.booking.model.BookingStatus;
import com.example.carrental.booking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookingService {
    
    private final BookingRepository bookingRepository;
    
    @Autowired
    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }
    
    public List<Booking> getBookingsByCustomerId(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }
    
    public List<Booking> getBookingsByVehicleId(Long vehicleId) {
        return bookingRepository.findByVehicleId(vehicleId);
    }
    
    public List<Booking> getBookingsByStatus(BookingStatus status) {
        return bookingRepository.findByStatus(status);
    }
    
    public List<Booking> getBookingsByCustomerAndStatus(Long customerId, BookingStatus status) {
        return bookingRepository.findByCustomerIdAndStatus(customerId, status);
    }
    
    public List<Booking> getUpcomingBookingsByCustomer(Long customerId) {
        return bookingRepository.findUpcomingBookingsByCustomer(customerId, LocalDateTime.now());
    }
    
    public List<Booking> getBookingsInDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return bookingRepository.findBookingsInDateRange(startDate, endDate);
    }
    
    public Booking createBooking(Booking booking) {
        // Check for conflicting bookings
        List<Booking> conflictingBookings = bookingRepository.findConflictingBookings(
            booking.getVehicleId(), booking.getStartDate(), booking.getEndDate());
        
        if (!conflictingBookings.isEmpty()) {
            throw new IllegalArgumentException("Vehicle is not available for the selected dates");
        }
        
        // Validate dates
        if (booking.getStartDate().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Start date cannot be in the past");
        }
        
        if (booking.getEndDate().isBefore(booking.getStartDate())) {
            throw new IllegalArgumentException("End date must be after start date");
        }
        
        booking.setStatus(BookingStatus.PENDING);
        return bookingRepository.save(booking);
    }
    
    public Booking updateBooking(Long id, Booking bookingDetails) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found with id: " + id));
        
        booking.setCustomerId(bookingDetails.getCustomerId());
        booking.setVehicleId(bookingDetails.getVehicleId());
        booking.setStartDate(bookingDetails.getStartDate());
        booking.setEndDate(bookingDetails.getEndDate());
        booking.setTotalAmount(bookingDetails.getTotalAmount());
        
        return bookingRepository.save(booking);
    }
    
    public Booking updateBookingStatus(Long id, BookingStatus status) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found with id: " + id));
        
        booking.setStatus(status);
        return bookingRepository.save(booking);
    }
    
    public Booking confirmBooking(Long id) {
        return updateBookingStatus(id, BookingStatus.CONFIRMED);
    }
    
    public Booking cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found with id: " + id));
        
        if (booking.getStatus() == BookingStatus.COMPLETED) {
            throw new IllegalArgumentException("Cannot cancel a completed booking");
        }
        
        return updateBookingStatus(id, BookingStatus.CANCELLED);
    }
    
    public void deleteBooking(Long id) {
        if (!bookingRepository.existsById(id)) {
            throw new IllegalArgumentException("Booking not found with id: " + id);
        }
        bookingRepository.deleteById(id);
    }
    
    public boolean isVehicleAvailable(Long vehicleId, LocalDateTime startDate, LocalDateTime endDate) {
        List<Booking> conflictingBookings = bookingRepository.findConflictingBookings(vehicleId, startDate, endDate);
        return conflictingBookings.isEmpty();
    }
} 