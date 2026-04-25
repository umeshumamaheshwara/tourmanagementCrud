package com.tekpyramid.tourmanagementcrud.booking.dto.bookingresponsedto;

import com.tekpyramid.tourmanagementcrud.common.constants.BookingStatus;
import com.tekpyramid.tourmanagementcrud.common.constants.PaymentStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponseDto {

    private Long id;

    // User info (minimal)
    private String userName;

    //  Package info
    private String packageName;

    //  Booking details
    private Integer numberOfPersons;
    private Double pricePerPerson;
    private Double totalAmount;

    //  Dates
    private LocalDate bookingDate;
    private LocalDate travelDate;

    //  Status
    private BookingStatus status;
    private PaymentStatus paymentStatus;

    //  Payment
    private String paymentId;

    //  Extra
    private String specialRequests;

}