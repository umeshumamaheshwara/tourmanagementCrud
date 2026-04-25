package com.tekpyramid.tourmanagementcrud.booking.dto.bookingrequestdto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;


@Data
@Builder
public class BookingRequestDto {

    @NotNull(message = "Package ID is required")
    private Long packageId;

    @NotNull(message = "Number of persons is required")
    @Min(value = 1, message = "At least 1 person is required")
    private Integer numberOfPersons;

    @NotNull(message = "Travel date is required")
    @Future(message = "Travel date must be in the future")
    private LocalDate travelDate;

    private String specialRequests;


}






