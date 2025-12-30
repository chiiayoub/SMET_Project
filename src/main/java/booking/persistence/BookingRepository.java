package booking.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import booking.model.BookingEntity;
import hh.inpt.smet.user.model.UserEntity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
    
    List<BookingEntity> findByUser(UserEntity user);
    
    List<BookingEntity> findByUserId(Long userId);
    
    List<BookingEntity> findByStatus(BookingEntity.BookingStatus status);
    
    Optional<BookingEntity> findByExternalBookingId(String externalBookingId);
    
    Optional<BookingEntity> findByPaymentReference(String paymentReference);
    
    @Query("SELECT b FROM BookingEntity b WHERE b.user.id = :userId AND b.status = 'CONFIRMED'")
    List<BookingEntity> findConfirmedBookingsByUser(@Param("userId") Long userId);
    
    @Query("SELECT b FROM BookingEntity b WHERE b.departureDateTime BETWEEN :startDate AND :endDate")
    List<BookingEntity> findBookingsByDateRange(@Param("startDate") LocalDateTime startDate, 
                                                @Param("endDate") LocalDateTime endDate);
    
    long countByUserIdAndStatus(Long userId, BookingEntity.BookingStatus status);
}