package com.tekpyramid.tourmanagementcrud.booking.service;

import com.tekpyramid.tourmanagementcrud.booking.dto.bookingrequestdto.BookingRequestDto;
import com.tekpyramid.tourmanagementcrud.booking.dto.bookingresponsedto.BookingResponseDto;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;

public interface BookingService {



    public BookingResponseDto addBooking(@Valid BookingRequestDto dto, Authentication authentication);

}
