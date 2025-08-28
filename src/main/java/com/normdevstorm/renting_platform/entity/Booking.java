package com.normdevstorm.renting_platform.entity;

import com.normdevstorm.renting_platform.common.enums.BookingStatus;
import com.normdevstorm.renting_platform.common.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;
@Entity
@Getter @Setter
@Table(name = "bookings")
public class Booking extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private  UUID id;
    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    private Item item;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "renter_id", nullable = false)
    private User renter;
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "owner_id", nullable = false)
//    private User owner;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int rentalHours;
    private double depositAmount;
    private double damageFee;
    @Enumerated(EnumType.STRING)
    private BookingStatus status = BookingStatus.PENDING;
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus = PaymentStatus.UNPAID;
    private String notes;
    private String cancellationReason;
}
