package com.oglcn.bank.account.application.service.handler.event;

import com.oglcn.bank.account.application.domain.core.entity.Account;
import com.oglcn.bank.account.application.domain.core.valueobject.Money;
import com.oglcn.bank.account.application.service.ports.output.AccountRepository;
import com.oglcn.bank.payload.account.AccountTransactionReversedSuccessEvent;
import com.oglcn.bank.payload.transaction.event.TransactionReversedEvent;
import com.oglcn.bank.publisher.event.account.AccountTransactionReversedSuccessEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class TransactionReversedEventHandler {

    private final AccountRepository accountRepository;

    private final AccountTransactionReversedSuccessEventPublisher accountTransactionReversedSuccessEventPublisher;

    public TransactionReversedEventHandler(AccountRepository accountRepository, AccountTransactionReversedSuccessEventPublisher accountTransactionReversedSuccessEventPublisher) {
        this.accountRepository = accountRepository;
        this.accountTransactionReversedSuccessEventPublisher = accountTransactionReversedSuccessEventPublisher;
    }

    public void handle(TransactionReversedEvent event) {
        Account receiverAccount = accountRepository.findByIdWithHistories(event.receiverAccountId())
                .orElseThrow(() -> new RuntimeException("account not found with this id:" + event.receiverAccountId().toString()));

        Account senderAccount = accountRepository.findByIdWithHistories(event.senderAccountId())
                .orElseThrow(() -> new RuntimeException("account not found with this id:" + event.senderAccountId().toString()));

        Money receiverMoney = receiverAccount.getMoney().subtract(new Money(event.amount(),event.currency()));

        receiverAccount.setMoney(receiverMoney);

        Money senderMoney = senderAccount.getMoney().add(new Money(event.amount(),event.currency()));

        senderAccount.setMoney(senderMoney);

        accountRepository.save(receiverAccount);
        accountRepository.save(senderAccount);

        accountTransactionReversedSuccessEventPublisher.publish(new AccountTransactionReversedSuccessEvent(
                event.correlationId(),
                event.transactionId()
        ));

    }
}
