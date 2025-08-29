package com.oglcn.bank.transaction.dataaccess.entity;

import com.oglcn.bank.valueobject.Currency;
import com.oglcn.bank.valueobject.TransactionStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Builder
@Getter
@Setter
public class TransactionEntity {
    @Id
    private UUID id;
    private UUID senderAccountId;
    private UUID receiverAccountId;
    private BigDecimal amount;
    private Currency currency;
    private TransactionStatus transactionStatus;
    private ZonedDateTime createdAt;
    private ZonedDateTime completedAt;
    private String failureReason;
}



