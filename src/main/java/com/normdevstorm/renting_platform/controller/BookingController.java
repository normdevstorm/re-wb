package com.normdevstorm.renting_platform.controller;

import com.normdevstorm.renting_platform.dto.booking.BookingRequestDto;
import com.normdevstorm.renting_platform.dto.booking.BookingResponseDto;
import com.normdevstorm.renting_platform.model.response.GenericResponse;
import com.normdevstorm.renting_platform.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bookings")
public class BookingController {
    @Autowired
    private BookingService bookingService;


    @PostMapping("/create")
    public ResponseEntity<GenericResponse<BookingResponseDto>> createBooking(@RequestBody BookingRequestDto bookingRequestDto) {
        BookingResponseDto bookingResponseDto = bookingService.createBooking(bookingRequestDto);
        // TODO: SAVE MESSAGE VAL INTO A CONSTANT
        GenericResponse<BookingResponseDto> response = GenericResponse.<BookingResponseDto>builder().success(true).data(bookingResponseDto).message("Renting item successfully !").build();
        return ResponseEntity.ok(response);
    }
}
