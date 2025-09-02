package com.oglcn.bank.transaction.application.service.port.handler.event;

import com.oglcn.bank.payload.account.AccountTransactionReversedSuccessEvent;
import com.oglcn.bank.transaction.application.service.port.output.TransactionRepository;
import com.oglcn.bank.transaction.domain.core.entity.Transaction;
import org.springframework.stereotype.Component;

@Component
public class AccountTransactionReversedSuccessHandler {

    private final TransactionRepository transactionRepository;

    public AccountTransactionReversedSuccessHandler(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void handle(AccountTransactionReversedSuccessEvent event){
        Transaction transaction = transactionRepository.getTransactionById(event.transactionId());

        if(transaction==null){
            throw new RuntimeException("transcation is null with this id :" + event.transactionId());
        }


        transaction.transactionStatusSetReversed();

        transactionRepository.saveTransaction(transaction);

    }
}
