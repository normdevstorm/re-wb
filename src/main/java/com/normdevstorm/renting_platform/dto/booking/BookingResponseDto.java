package com.normdevstorm.renting_platform.dto.booking;

import com.normdevstorm.renting_platform.common.enums.BookingStatus;
import com.normdevstorm.renting_platform.common.enums.PaymentStatus;
import com.normdevstorm.renting_platform.dto.item.ItemResponseDto;
import com.normdevstorm.renting_platform.entity.*;
import lombok.Value;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO for {@link Booking}
 */
@Value
public class BookingResponseDto implements Serializable {
    UUID id;
    LocalDateTime createdAt;
    ItemResponseDto item;
    UUID renterId;
    LocalDateTime startTime;
    LocalDateTime endTime;
    int rentalHours;
    double depositAmount;
    double damageFee;
    BookingStatus status;
    PaymentStatus paymentStatus;
    String notes;
    String cancellationReason;
}