package com.tekpyramid.tourmanagementcrud.payment.dto.paymentrequestdto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentRequestDto {

    @NotNull(message = "Booking ID is required")
    private Long bookingId;

    @NotNull(message = "Payment method is required")
    @Pattern(
            regexp = "RAZORPAY|PAYPAL",
            message = "Payment method must be RAZORPAY or PAYPAL"
    )
    private String paymentMethod;
}