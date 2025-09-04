package com.oglcn.bank.payload.account;

import java.util.UUID;

public record AccountTransactionSuccessEvent(
        String correlationId,
        UUID transactionId,
        UUID senderAccountId,
        UUID receiverAccountId
) implements AccountEvent {
}
