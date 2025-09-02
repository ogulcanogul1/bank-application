package com.oglcn.bank.transaction.application.service.port.handler.event;

import com.oglcn.bank.payload.account.AccountTransactionSuccessEvent;
import com.oglcn.bank.transaction.application.service.port.output.TransactionRepository;
import com.oglcn.bank.transaction.domain.core.entity.Transaction;
import org.springframework.stereotype.Component;

@Component
public class AccountTransactionSuccessHandler {

    private final TransactionRepository transactionRepository;

    public AccountTransactionSuccessHandler(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void handle(AccountTransactionSuccessEvent event){
        Transaction transaction = transactionRepository.getTransactionById(event.transactionId());
        transaction.transactionStatusSetSuccess();
        transactionRepository.saveTransaction(transaction);
    }
}
