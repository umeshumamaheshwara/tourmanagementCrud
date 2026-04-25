package com.tekpyramid.tourmanagementcrud.booking.controller;

import com.tekpyramid.tourmanagementcrud.booking.dto.bookingrequestdto.BookingRequestDto;
import com.tekpyramid.tourmanagementcrud.booking.service.BookingService;
import com.tekpyramid.tourmanagementcrud.common.commonResponse.CommonResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@Slf4j
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<CommonResponse> createBooking(
            @Valid @RequestBody BookingRequestDto bookingRequestDto,
            Authentication authentication) {

        log.info("API: Create Booking called");

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CommonResponse(false,
                        "Booking created successfully",
                        bookingService.addBooking(bookingRequestDto, authentication)));
    }

}


