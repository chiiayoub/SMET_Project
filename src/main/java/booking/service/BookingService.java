package booking.service;


import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import booking.dto.BookingDTO;
import booking.model.BookingEntity;
import booking.persistence.BookingRepository;
import hh.inpt.smet.user.model.UserEntity;
import hh.inpt.smet.user.persistence.UserRepository;

@Service
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
    }

    // Get current authenticated user
    private UserEntity getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Create booking
    public BookingDTO.BookingResponse createBooking(BookingDTO.BookingRequest request) {
        UserEntity user = getCurrentUser();
        
        // Create booking entity
        BookingEntity booking = new BookingEntity();
        booking.setUser(user);
        booking.setFlightNumber(request.getFlightNumber());
        booking.setDepartureCity(request.getDepartureCity());
        booking.setArrivalCity(request.getArrivalCity());
        booking.setDepartureDateTime(request.getDepartureDateTime());
        booking.setArrivalDateTime(request.getArrivalDateTime());
        booking.setPrice(request.getPrice());
        booking.setStatus(BookingEntity.BookingStatus.PENDING);
        
        // Generate mock external references (will be replaced with real integrations)
        booking.setExternalBookingId("MOCK-AIR-" + System.currentTimeMillis());
        booking.setPaymentReference("MOCK-PAY-" + System.currentTimeMillis());
        booking.setStatus(BookingEntity.BookingStatus.CONFIRMED);
        
        booking = bookingRepository.save(booking);
        
        return convertToResponse(booking);
    }

    // Get all bookings for current user
    public List<BookingDTO.BookingResponse> getUserBookings() {
        UserEntity user = getCurrentUser();
        List<BookingEntity> bookings = bookingRepository.findByUser(user);
        
        return bookings.stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get booking by ID
    public BookingDTO.BookingResponse getBookingById(Long bookingId) {
        UserEntity user = getCurrentUser();
        BookingEntity booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NoSuchElementException("Booking not found with id: " + bookingId));
        
        // Security check: user can only access their own bookings
        if (!booking.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Access denied: You can only view your own bookings");
        }
        
        return convertToResponse(booking);
    }

    // Update booking
    public BookingDTO.BookingResponse updateBooking(Long bookingId, BookingDTO.BookingUpdateRequest request) {
        UserEntity user = getCurrentUser();
        BookingEntity booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NoSuchElementException("Booking not found with id: " + bookingId));
        
        // Security check
        if (!booking.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Access denied: You can only update your own bookings");
        }
        
        // Check if booking can be updated
        if (booking.getStatus() != BookingEntity.BookingStatus.CONFIRMED) {
            throw new RuntimeException("Only confirmed bookings can be updated");
        }
        
        // Update fields
        if (request.getFlightNumber() != null) {
            booking.setFlightNumber(request.getFlightNumber());
        }
        if (request.getDepartureDateTime() != null) {
            booking.setDepartureDateTime(request.getDepartureDateTime());
        }
        if (request.getArrivalDateTime() != null) {
            booking.setArrivalDateTime(request.getArrivalDateTime());
        }
        
        booking = bookingRepository.save(booking);
        
        return convertToResponse(booking);
    }

    // Cancel booking
    public BookingDTO.BookingResponse cancelBooking(Long bookingId) {
        UserEntity user = getCurrentUser();
        BookingEntity booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NoSuchElementException("Booking not found with id: " + bookingId));
        
        // Security check
        if (!booking.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Access denied: You can only cancel your own bookings");
        }
        
        // Check if booking can be cancelled
        if (booking.getStatus() == BookingEntity.BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking is already cancelled");
        }
        
        if (booking.getStatus() == BookingEntity.BookingStatus.COMPLETED) {
            throw new RuntimeException("Completed bookings cannot be cancelled");
        }
        
        // Update status
        booking.setStatus(BookingEntity.BookingStatus.CANCELLED);
        booking = bookingRepository.save(booking);
        
        return convertToResponse(booking);
    }

    // Get bookings by status
    public List<BookingDTO.BookingResponse> getBookingsByStatus(String status) {
        UserEntity user = getCurrentUser();
        
        try {
            BookingEntity.BookingStatus bookingStatus = BookingEntity.BookingStatus.valueOf(status.toUpperCase());
            List<BookingEntity> bookings = bookingRepository.findByUser(user).stream()
                    .filter(b -> b.getStatus() == bookingStatus)
                    .toList();
            
            return bookings.stream()
                    .map(this::convertToResponse)
                    .toList();
                    
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid status: " + status);
        }
    }

    // Get booking statistics for current user
    public BookingStatistics getBookingStatistics() {
        UserEntity user = getCurrentUser();
        
        long totalBookings = bookingRepository.countByUserIdAndStatus(user.getId(), null);
        long confirmedBookings = bookingRepository.countByUserIdAndStatus(
            user.getId(), BookingEntity.BookingStatus.CONFIRMED);
        long cancelledBookings = bookingRepository.countByUserIdAndStatus(
            user.getId(), BookingEntity.BookingStatus.CANCELLED);
        long completedBookings = bookingRepository.countByUserIdAndStatus(
            user.getId(), BookingEntity.BookingStatus.COMPLETED);
        
        return new BookingStatistics(totalBookings, confirmedBookings, cancelledBookings, completedBookings);
    }

    // Helper method to convert Entity to DTO
    private BookingDTO.BookingResponse convertToResponse(BookingEntity booking) {
        return new BookingDTO.BookingResponse(
            booking.getId(),
            booking.getUser().getId(),
            booking.getFlightNumber(),
            booking.getDepartureCity(),
            booking.getArrivalCity(),
            booking.getDepartureDateTime(),
            booking.getArrivalDateTime(),
            booking.getPrice(),
            booking.getStatus().name(),
            booking.getExternalBookingId(),
            booking.getPaymentReference(),
            booking.getCreatedAt(),
            booking.getUpdatedAt()
        );
    }
    
    // Inner class for statistics
    public static class BookingStatistics {
        private long totalBookings;
        private long confirmedBookings;
        private long cancelledBookings;
        private long completedBookings;
        
        public BookingStatistics(long totalBookings, long confirmedBookings, 
                                long cancelledBookings, long completedBookings) {
            this.totalBookings = totalBookings;
            this.confirmedBookings = confirmedBookings;
            this.cancelledBookings = cancelledBookings;
            this.completedBookings = completedBookings;
        }
        
        public long getTotalBookings() { return totalBookings; }
        public long getConfirmedBookings() { return confirmedBookings; }
        public long getCancelledBookings() { return cancelledBookings; }
        public long getCompletedBookings() { return completedBookings; }
    }
}