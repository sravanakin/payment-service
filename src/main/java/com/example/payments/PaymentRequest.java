package com.example.payments;
import jakarta.validation.constraints.*;import java.math.BigDecimal;
public record PaymentRequest(@NotNull @DecimalMin("0.01") @Digits(integer=17,fraction=2) BigDecimal amount,@NotBlank @Pattern(regexp="[A-Z]{3}") String currency){}
