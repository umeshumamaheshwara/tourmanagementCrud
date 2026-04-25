package com.tekpyramid.tourmanagementcrud.payment.dto.paymentverifydto;

import lombok.Data;

@Data
public class PaymentVerifyDto {
    private String orderId;
    private String paymentId;
    private String signature;
}
