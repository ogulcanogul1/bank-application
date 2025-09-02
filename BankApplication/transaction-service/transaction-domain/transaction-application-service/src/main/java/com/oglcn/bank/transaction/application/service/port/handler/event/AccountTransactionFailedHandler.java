package com.oglcn.bank.transaction.application.service.port.handler.event;

import com.oglcn.bank.payload.account.AccountTransactionFailedEvent;
import com.oglcn.bank.transaction.application.service.port.output.TransactionRepository;
import com.oglcn.bank.transaction.domain.core.entity.Transaction;
import com.oglcn.bank.transaction.domain.core.valueObject.FailureReason;
import org.springframework.stereotype.Component;

@Component
public class AccountTransactionFailedHandler {

    private final TransactionRepository transactionRepository;

    public AccountTransactionFailedHandler(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void handle(AccountTransactionFailedEvent event){
        Transaction transaction = transactionRepository.getTransactionById(event.transactionId());

        transaction.transactionStatusSetFailed();

        transaction.setFailureReason(new FailureReason(event.failureMessage()));

        transactionRepository.saveTransaction(transaction);
    }
}
