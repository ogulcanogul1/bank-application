package com.oglcn.bank.payload.account;

import java.util.UUID;

public record AccountTransactionReversedSuccessEvent(
        UUID transactionId
) implements AccountEvent {
}
