package com.example.payments;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
@RestController @RequestMapping("/api/payments")
public class PaymentController {
 private final PaymentService service;
 public PaymentController(PaymentService service){this.service=service;}
 @PostMapping public ResponseEntity<PaymentResponse> create(@Valid @RequestBody PaymentRequest request,
  @RequestHeader("Idempotency-Key") String key){return ResponseEntity.ok(PaymentResponse.from(service.create(request,key)));}
 @GetMapping("/{id}") public PaymentResponse get(@PathVariable UUID id){return PaymentResponse.from(service.get(id));}
 @PostMapping("/{id}/refund") public PaymentResponse refund(@PathVariable UUID id){return PaymentResponse.from(service.refund(id));}
}
