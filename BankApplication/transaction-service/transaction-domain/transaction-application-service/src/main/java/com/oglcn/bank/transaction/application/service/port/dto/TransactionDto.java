package com.oglcn.bank.transaction.application.service.port.dto;

import com.oglcn.bank.valueobject.Currency;
import com.oglcn.bank.valueobject.TransactionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class TransactionDto {
    private UUID senderAccountId;
    private UUID receiverAccountId;
    private BigDecimal amount;
    private Currency currency;
    private TransactionStatus status;
    private ZonedDateTime initiatedAt;
    private ZonedDateTime completedAt;
    private String failureReason;
}
