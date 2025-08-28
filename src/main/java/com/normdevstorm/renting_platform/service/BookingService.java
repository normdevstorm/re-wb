package com.normdevstorm.renting_platform.service;

import com.normdevstorm.renting_platform.dto.booking.BookingRequestDto;
import com.normdevstorm.renting_platform.dto.booking.BookingResponseDto;
import com.normdevstorm.renting_platform.entity.Booking;
import com.normdevstorm.renting_platform.mapper.booking.BookingMapper;
import com.normdevstorm.renting_platform.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;


    @Autowired
    public BookingService(BookingRepository bookingRepository, BookingMapper bookingMapper) {
        this.bookingRepository = bookingRepository;
        this.bookingMapper = bookingMapper;
    }


    public BookingResponseDto createBooking(BookingRequestDto bookingRequestDto) {
        try {
            Booking createdBooking = bookingMapper.toEntity(bookingRequestDto);
            return bookingMapper.toDto(bookingRepository.save(createdBooking));
        } catch (Exception e) {
            throw new RuntimeException("Failed to create booking: " + e.getMessage());
        }
    }
}
