package com.tekpyramid.tourmanagementcrud.payment.dto.paymentresponsetdto;


import com.tekpyramid.tourmanagementcrud.common.constants.PaymentStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponseDto {

    private Long paymentId;

    private Long bookingId;

    private Double amount;

    private PaymentStatus status;

    private String paymentMethod; // ✅ KEEP STRING

    private String transactionId;
}