package com.oglcn.bank.account.application.service.handler.event;

import com.oglcn.bank.account.application.domain.core.entity.Account;
import com.oglcn.bank.account.application.domain.core.valueobject.Money;
import com.oglcn.bank.account.application.service.feignclient.CustomerFeignClient;
import com.oglcn.bank.account.application.service.ports.output.AccountRepository;
import com.oglcn.bank.payload.account.AccountTransactionSuccessEvent;
import com.oglcn.bank.payload.transaction.event.TransactionCreatedEvent;
import com.oglcn.bank.publisher.event.account.AccountTransactionSuccessEventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class TransactionCreatedEventHandler {

    private final AccountRepository accountRepository;
    private final AccountTransactionSuccessEventPublisher transactionSuccessEventPublisher;
    private final CustomerFeignClient customerFeignClient;

    @Transactional
    public void handle(TransactionCreatedEvent transactionCreatedEvent){


        Account receiverAccount = accountRepository.findByIdWithHistories(transactionCreatedEvent.receiverAccountId())
                .orElseThrow(() -> new RuntimeException("receiver account not found"));
        Account senderAccount = accountRepository.findByIdWithHistories(transactionCreatedEvent.senderAccountId())
                .orElseThrow(() -> new RuntimeException("sender account not found"));


        Money receiverAccountNewMoney = receiverAccount.getMoney().add(new Money(transactionCreatedEvent.amount(),transactionCreatedEvent.currency()));

        receiverAccount.setMoney(receiverAccountNewMoney);


        Money senderAccountNewMoney = senderAccount.getMoney().subtract(new Money(transactionCreatedEvent.amount(),transactionCreatedEvent.currency()));

        senderAccount.setMoney(senderAccountNewMoney);


        accountRepository.save(receiverAccount);

        accountRepository.save(senderAccount);
        transactionSuccessEventPublisher.publish(
                new AccountTransactionSuccessEvent(
                        transactionCreatedEvent.correlationId(),
                        transactionCreatedEvent.transactionId(),
                        transactionCreatedEvent.senderAccountId(),
                        transactionCreatedEvent.receiverAccountId()
                ),
                transactionCreatedEvent.transactionId().toString());
    }
}
