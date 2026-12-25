package com.example.payments;
import java.math.BigDecimal;
import java.util.UUID;
public record PaymentResponse(UUID id, BigDecimal amount, String currency, Payment.Status status) {
 public static PaymentResponse from(Payment p){return new PaymentResponse(p.getId(),p.getAmount(),p.getCurrency(),p.getStatus());}
}
