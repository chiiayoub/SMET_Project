package booking.model;

import jakarta.persistence.*;
import hh.inpt.smet.user.model.UserEntity;
import java.time.LocalDateTime;

@Entity
@Table(name = "BOOKINGS")
public class BookingEntity {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;
    
    private String flightNumber;
    private String departureCity;
    private String arrivalCity;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private Double price;
    
    @Enumerated(EnumType.STRING)
    private BookingStatus status;
    
    private String externalBookingId;
    private String paymentReference;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public enum BookingStatus {
        PENDING, CONFIRMED, CANCELLED, COMPLETED, FAILED
    }
    
    public BookingEntity() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public BookingEntity(Long id, UserEntity user, String flightNumber, 
                        String departureCity, String arrivalCity,
                        LocalDateTime departureDateTime, LocalDateTime arrivalDateTime,
                        Double price, BookingStatus status, 
                        String externalBookingId, String paymentReference) {
        this();
        this.id = id;
        this.user = user;
        this.flightNumber = flightNumber;
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
        this.departureDateTime = departureDateTime;
        this.arrivalDateTime = arrivalDateTime;
        this.price = price;
        this.status = status;
        this.externalBookingId = externalBookingId;
        this.paymentReference = paymentReference;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public UserEntity getUser() { return user; }
    public void setUser(UserEntity user) { this.user = user; }
    
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    
    public String getDepartureCity() { return departureCity; }
    public void setDepartureCity(String departureCity) { this.departureCity = departureCity; }
    
    public String getArrivalCity() { return arrivalCity; }
    public void setArrivalCity(String arrivalCity) { this.arrivalCity = arrivalCity; }
    
    public LocalDateTime getDepartureDateTime() { return departureDateTime; }
    public void setDepartureDateTime(LocalDateTime departureDateTime) { 
        this.departureDateTime = departureDateTime; 
    }
    
    public LocalDateTime getArrivalDateTime() { return arrivalDateTime; }
    public void setArrivalDateTime(LocalDateTime arrivalDateTime) { 
        this.arrivalDateTime = arrivalDateTime; 
    }
    
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    
    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { 
        this.status = status; 
        this.updatedAt = LocalDateTime.now();
    }
    
    public String getExternalBookingId() { return externalBookingId; }
    public void setExternalBookingId(String externalBookingId) { 
        this.externalBookingId = externalBookingId; 
    }
    
    public String getPaymentReference() { return paymentReference; }
    public void setPaymentReference(String paymentReference) { 
        this.paymentReference = paymentReference; 
    }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}