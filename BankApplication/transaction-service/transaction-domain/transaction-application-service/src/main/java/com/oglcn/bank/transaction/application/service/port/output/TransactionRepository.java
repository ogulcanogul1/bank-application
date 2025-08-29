package com.oglcn.bank.transaction.application.service.port.output;

import com.oglcn.bank.transaction.domain.core.entity.Transaction;

public interface TransactionRepository {

    Transaction saveTransaction(Transaction transaction);
}
