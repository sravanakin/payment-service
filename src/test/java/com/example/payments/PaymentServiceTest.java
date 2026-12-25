package com.example.payments;
import org.junit.jupiter.api.Test;import org.junit.jupiter.api.extension.ExtendWith;import org.mockito.InjectMocks;import org.mockito.Mock;import org.mockito.junit.jupiter.MockitoExtension;import org.springframework.web.server.ResponseStatusException;import java.math.BigDecimal;import java.util.Optional;import static org.junit.jupiter.api.Assertions.*;import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class) class PaymentServiceTest {
 @Mock PaymentRepository repository;@InjectMocks PaymentService service;
 @Test void createsPayment(){when(repository.findByIdempotencyKey("k")).thenReturn(Optional.empty());when(repository.saveAndFlush(any(Payment.class))).thenAnswer(i->i.getArgument(0));assertEquals(Payment.Status.SUCCESS,service.create(new PaymentRequest(new BigDecimal("50.00"),"INR"),"k").getStatus());}
 @Test void duplicateReturnsExisting(){Payment p=new Payment("k",new BigDecimal("50.00"),"INR");when(repository.findByIdempotencyKey("k")).thenReturn(Optional.of(p));assertSame(p,service.create(new PaymentRequest(new BigDecimal("50.00"),"INR"),"k"));verify(repository,never()).saveAndFlush(any());}
 @Test void conflictingDuplicateRejected(){when(repository.findByIdempotencyKey("k")).thenReturn(Optional.of(new Payment("k",new BigDecimal("50.00"),"INR")));assertThrows(ResponseStatusException.class,()->service.create(new PaymentRequest(new BigDecimal("60.00"),"INR"),"k"));}
}
