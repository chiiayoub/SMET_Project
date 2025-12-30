package booking.dto;

import java.time.LocalDateTime;

public class BookingDTO {
    
    public static class BookingRequest {
        private String flightNumber;
        private String departureCity;
        private String arrivalCity;
        private LocalDateTime departureDateTime;
        private LocalDateTime arrivalDateTime;
        private Double price;
        
        public BookingRequest() {}
        
        public BookingRequest(String flightNumber, String departureCity, String arrivalCity,
                             LocalDateTime departureDateTime, LocalDateTime arrivalDateTime,
                             Double price) {
            this.flightNumber = flightNumber;
            this.departureCity = departureCity;
            this.arrivalCity = arrivalCity;
            this.departureDateTime = departureDateTime;
            this.arrivalDateTime = arrivalDateTime;
            this.price = price;
        }
        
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
    }
    
    public static class BookingResponse {
        private Long id;
        private Long userId;
        private String flightNumber;
        private String departureCity;
        private String arrivalCity;
        private LocalDateTime departureDateTime;
        private LocalDateTime arrivalDateTime;
        private Double price;
        private String status;
        private String externalBookingId;
        private String paymentReference;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        
        public BookingResponse() {}
        
        public BookingResponse(Long id, Long userId, String flightNumber, 
                              String departureCity, String arrivalCity,
                              LocalDateTime departureDateTime, LocalDateTime arrivalDateTime,
                              Double price, String status, 
                              String externalBookingId, String paymentReference,
                              LocalDateTime createdAt, LocalDateTime updatedAt) {
            this.id = id;
            this.userId = userId;
            this.flightNumber = flightNumber;
            this.departureCity = departureCity;
            this.arrivalCity = arrivalCity;
            this.departureDateTime = departureDateTime;
            this.arrivalDateTime = arrivalDateTime;
            this.price = price;
            this.status = status;
            this.externalBookingId = externalBookingId;
            this.paymentReference = paymentReference;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }
        
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        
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
        
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        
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
    
    public static class BookingUpdateRequest {
        private String flightNumber;
        private LocalDateTime departureDateTime;
        private LocalDateTime arrivalDateTime;
        
        public BookingUpdateRequest() {}
        
        public BookingUpdateRequest(String flightNumber, LocalDateTime departureDateTime, 
                                   LocalDateTime arrivalDateTime) {
            this.flightNumber = flightNumber;
            this.departureDateTime = departureDateTime;
            this.arrivalDateTime = arrivalDateTime;
        }
        
        public String getFlightNumber() { return flightNumber; }
        public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
        
        public LocalDateTime getDepartureDateTime() { return departureDateTime; }
        public void setDepartureDateTime(LocalDateTime departureDateTime) { 
            this.departureDateTime = departureDateTime; 
        }
        
        public LocalDateTime getArrivalDateTime() { return arrivalDateTime; }
        public void setArrivalDateTime(LocalDateTime arrivalDateTime) { 
            this.arrivalDateTime = arrivalDateTime; 
        }
    }
}