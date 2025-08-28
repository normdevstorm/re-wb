package com.normdevstorm.renting_platform.dto.booking;

import lombok.Getter;
import lombok.Setter;
import lombok.Value;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO for {@link com.normdevstorm.renting_platform.entity.Booking}
 */
@Getter
@Setter
@Value
public class BookingRequestDto implements Serializable {
    UUID itemId;
    UUID renterId;
    LocalDateTime startTime;
    LocalDateTime endTime;
    LocalDateTime createdAt;
    int rentalHours;
    double depositAmount;
    double damageFee;
    String notes;
}