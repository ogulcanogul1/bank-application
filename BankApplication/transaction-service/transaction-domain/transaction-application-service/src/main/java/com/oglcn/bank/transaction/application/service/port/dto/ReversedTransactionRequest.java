package com.oglcn.bank.transaction.application.service.port.dto;

import com.oglcn.bank.valueobject.Currency;

import java.math.BigDecimal;
import java.util.UUID;

public record ReversedTransactionRequest(
        UUID transactionId,
        UUID senderAccountId,
        UUID receiverAccountId,
        BigDecimal amount,
        Currency currency
) {
}
