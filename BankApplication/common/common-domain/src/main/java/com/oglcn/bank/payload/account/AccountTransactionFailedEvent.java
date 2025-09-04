package com.oglcn.bank.payload.account;

import java.util.UUID;

public record AccountTransactionFailedEvent(
        String correlationId,
        UUID transactionId,
        UUID senderAccountId,
        UUID receiverAccountId,
        String failureMessage
) implements AccountEvent {
}
