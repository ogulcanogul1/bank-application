package com.oglcn.bank.transaction.application.service.port.output;

import com.oglcn.bank.transaction.domain.core.entity.Transaction;

import java.util.UUID;

public interface TransactionRepository {

    Transaction saveTransaction(Transaction transaction);
    Transaction getTransactionById(UUID transactionId);
}
