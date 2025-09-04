package com.oglcn.bank.account.application.service.exception;

import java.util.UUID;

public class AccountOperationException extends RuntimeException
{
    private final String correlationId;
    private final UUID transactionId;
    private final UUID senderAccount;
    private final UUID receiverAccount;
    public AccountOperationException(String correlationId,String message, UUID transactionId, UUID senderAccount, UUID receiverAccount) {
        super(message);
        this.correlationId = correlationId;
        this.transactionId = transactionId;
        this.senderAccount = senderAccount;
        this.receiverAccount = receiverAccount;
    }

    public UUID getSenderAccount() {
        return senderAccount;
    }

    public UUID getReceiverAccount() {
        return receiverAccount;
    }

    public UUID getTransactionId() {
        return transactionId;
    }

    public String getCorrelationId() {
        return correlationId;
    }
}
