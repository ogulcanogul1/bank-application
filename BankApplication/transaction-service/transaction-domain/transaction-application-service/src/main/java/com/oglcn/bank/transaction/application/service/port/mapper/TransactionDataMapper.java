package com.oglcn.bank.transaction.application.service.port.mapper;

import com.oglcn.bank.transaction.application.service.port.dto.CreateTransactionRequest;
import com.oglcn.bank.transaction.domain.core.entity.Transaction;
import com.oglcn.bank.transaction.domain.core.valueObject.Money;
import com.oglcn.bank.valueobject.AccountId;
import org.springframework.stereotype.Component;

@Component
public class TransactionDataMapper {

    public Transaction createTransactionRequestToTransactionDto(CreateTransactionRequest createTransactionRequest){

        Transaction.builder()
                .withSenderAccountId(new AccountId(createTransactionRequest.senderAccountId()))
                .withReceiverAccountId(new AccountId(createTransactionRequest.receiverAccountId()))
                .withMoney(new Money(createTransactionRequest.amount(),createTransactionRequest.currency()))
                .build();
    }
}

//UUID senderAccountId,
//UUID receiverAccountId,
//BigDecimal amount,
//Currency currency
