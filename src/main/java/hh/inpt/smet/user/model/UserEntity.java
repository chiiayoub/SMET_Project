package hh.inpt.smet.user.model;

import jakarta.persistence.*;
import booking.model.BookingEntity;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "USERS")
public class UserEntity {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String email;
    
    private String fullName;
    private String hidden;
    
    @Column(nullable = false)
    private String password;
    
    @Enumerated(EnumType.STRING)
    private UserRole role;
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<BookingEntity> bookings = new ArrayList<>();
    
    public enum UserRole {
        USER, ADMIN
    }
    
    public UserEntity() {}
    
    public UserEntity(Long id, String email, String fullName, String hidden, 
                     String password, UserRole role) {
        this.id = id;
        this.email = email;
        this.fullName = fullName;
        this.hidden = hidden;
        this.password = password;
        this.role = role;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getHidden() { return hidden; }
    public void setHidden(String hidden) { this.hidden = hidden; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
    
    public List<BookingEntity> getBookings() { return bookings; }
    public void setBookings(List<BookingEntity> bookings) { this.bookings = bookings; }
}