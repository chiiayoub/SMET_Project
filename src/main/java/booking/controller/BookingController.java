package booking.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import  booking.dto.BookingDTO;
import  booking.service.BookingService;
import  booking.service.BookingService.BookingStatistics;

@RestController
@RequestMapping("/api/bookings")
@PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingDTO.BookingResponse> createBooking(
            @RequestBody BookingDTO.BookingRequest request) {
        BookingDTO.BookingResponse response = bookingService.createBooking(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<BookingDTO.BookingResponse> getUserBookings() {
        return bookingService.getUserBookings();
    }

    @GetMapping("/{id}")
    public BookingDTO.BookingResponse getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }

    @PutMapping("/{id}")
    public BookingDTO.BookingResponse updateBooking(
            @PathVariable Long id,
            @RequestBody BookingDTO.BookingUpdateRequest request) {
        return bookingService.updateBooking(id, request);
    }

    @DeleteMapping("/{id}/cancel")
    public BookingDTO.BookingResponse cancelBooking(@PathVariable Long id) {
        return bookingService.cancelBooking(id);
    }

    @GetMapping("/status/{status}")
    public List<BookingDTO.BookingResponse> getBookingsByStatus(@PathVariable String status) {
        return bookingService.getBookingsByStatus(status);
    }

    @GetMapping("/statistics")
    public BookingStatistics getBookingStatistics() {
        return bookingService.getBookingStatistics();
    }
}