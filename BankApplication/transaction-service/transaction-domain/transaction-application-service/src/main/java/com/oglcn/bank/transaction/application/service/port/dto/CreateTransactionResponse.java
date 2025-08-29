package com.oglcn.bank.transaction.application.service.port.dto;

import java.util.UUID;

public record CreateTransactionResponse(
        UUID transactionId
) {
}
