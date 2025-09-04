package com.oglcn.bank.payload.account;

import java.util.UUID;

public record AccountTransactionReversedSuccessEvent(
        String correlationId,
        UUID transactionId
) implements AccountEvent {
}
