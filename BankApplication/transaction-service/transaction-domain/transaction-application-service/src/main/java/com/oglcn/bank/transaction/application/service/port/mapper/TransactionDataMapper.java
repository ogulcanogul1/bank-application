package com.oglcn.bank.transaction.application.service.port.mapper;

import com.oglcn.bank.transaction.application.service.port.dto.CreateTransactionRequest;
import com.oglcn.bank.transaction.application.service.port.dto.ReversedTransactionRequest;
import com.oglcn.bank.transaction.application.service.port.dto.TransactionDto;
import com.oglcn.bank.transaction.domain.core.entity.Transaction;
import com.oglcn.bank.transaction.domain.core.valueObject.Money;
import com.oglcn.bank.valueobject.AccountId;
import com.oglcn.bank.valueobject.TransactionId;
import com.oglcn.bank.valueobject.TransactionStatus;
import org.springframework.stereotype.Component;

@Component
public class TransactionDataMapper {

    public Transaction createTransactionRequestToTransaction(CreateTransactionRequest createTransactionRequest){

        return Transaction.builder()
                .withSenderAccountId(new AccountId(createTransactionRequest.senderAccountId()))
                .withReceiverAccountId(new AccountId(createTransactionRequest.receiverAccountId()))
                .withMoney(new Money(createTransactionRequest.amount(),createTransactionRequest.currency()))
                .build();
    }

    public TransactionDto transactionToTransactionDto(Transaction transaction){
        return TransactionDto.builder()
                .receiverAccountId(transaction.getReceiverAccountId().getValue())
                .senderAccountId(transaction.getSenderAccountId().getValue())
                .status(transaction.getStatus())
                .currency(transaction.getMoney().getCurrency())
                .amount(transaction.getMoney().getAmount())
                .initiatedAt(transaction.getInitiatedAt())
                .completedAt(transaction.getCompletedAt())
                .failureReason(transaction.getFailureReason().getReason())
                .build();
    }

    public Transaction reversedTransactionRequestToTransaction(ReversedTransactionRequest reversedTransactionRequest) {
        return Transaction.builder()
                .withId(new TransactionId(reversedTransactionRequest.transactionId()))
                .withSenderAccountId(new AccountId(reversedTransactionRequest.senderAccountId()))
                .withReceiverAccountId(new AccountId(reversedTransactionRequest.receiverAccountId()))
                .withMoney(new Money(reversedTransactionRequest.amount(),reversedTransactionRequest.currency()))
                .build();
    }
}


