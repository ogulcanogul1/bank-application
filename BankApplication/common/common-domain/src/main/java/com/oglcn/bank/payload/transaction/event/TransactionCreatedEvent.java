package com.oglcn.bank.payload.transaction.event;

import com.oglcn.bank.valueobject.Currency;

import java.math.BigDecimal;
import java.util.UUID;

public record TransactionCreatedEvent(
                                      String correlationId,
                                      UUID transactionId,
                                      UUID senderAccountId,
                                      UUID receiverAccountId,
                                      BigDecimal amount,
                                      Currency  currency) implements TransactionEvent {


}
