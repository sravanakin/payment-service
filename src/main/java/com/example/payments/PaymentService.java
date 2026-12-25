package com.example.payments;
import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import org.springframework.http.HttpStatus;import org.springframework.web.server.ResponseStatusException;import java.util.*;
@Service public class PaymentService {
 private final PaymentRepository repository;
 public PaymentService(PaymentRepository repository){this.repository=repository;}
 @Transactional public Payment create(PaymentRequest request,String key){
  if(key==null||key.isBlank()||key.length()>128)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid Idempotency-Key");
  return repository.findByIdempotencyKey(key).map(existing->{
   if(existing.getAmount().compareTo(request.amount())!=0||!existing.getCurrency().equals(request.currency()))throw new ResponseStatusException(HttpStatus.CONFLICT,"Idempotency key reused with different request");
   return existing;
  }).orElseGet(()->repository.saveAndFlush(new Payment(key,request.amount(),request.currency())));
 }
 @Transactional(readOnly=true) public Payment get(UUID id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Payment not found"));}
 @Transactional public Payment refund(UUID id){Payment payment=repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Payment not found"));if(payment.getStatus()==Payment.Status.REFUNDED)throw new ResponseStatusException(HttpStatus.CONFLICT,"Already refunded");payment.refund();return payment;}
}
