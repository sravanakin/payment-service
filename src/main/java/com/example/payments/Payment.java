package com.example.payments;
import jakarta.persistence.*;import java.math.BigDecimal;import java.util.UUID;
@Entity @Table(name="payments",uniqueConstraints=@UniqueConstraint(columnNames="idempotency_key"))
public class Payment {
 @Id private UUID id;
 @Column(name="idempotency_key",nullable=false,updatable=false,length=128) private String idempotencyKey;
 @Column(nullable=false,precision=19,scale=2) private BigDecimal amount;
 @Column(nullable=false,length=3) private String currency;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Status status;
 @Version private Long version;
 protected Payment(){}
 public Payment(String key,BigDecimal amount,String currency){this.id=UUID.randomUUID();this.idempotencyKey=key;this.amount=amount;this.currency=currency;this.status=Status.SUCCESS;}
 public UUID getId(){return id;} public String getIdempotencyKey(){return idempotencyKey;} public BigDecimal getAmount(){return amount;} public String getCurrency(){return currency;} public Status getStatus(){return status;}
 public void refund(){status=Status.REFUNDED;} public enum Status{SUCCESS,REFUNDED}
}
