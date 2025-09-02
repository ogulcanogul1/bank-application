package com.oglcn.bank.transaction.dataaccess.mapper;

import com.oglcn.bank.transaction.dataaccess.entity.TransactionEntity;
import com.oglcn.bank.transaction.domain.core.entity.Transaction;
import com.oglcn.bank.transaction.domain.core.valueObject.FailureReason;
import com.oglcn.bank.transaction.domain.core.valueObject.Money;
import com.oglcn.bank.valueobject.AccountId;
import com.oglcn.bank.valueobject.TransactionId;
import org.springframework.stereotype.Component;

@Component
public class TransactionDataAccessMapper {


    public TransactionEntity transactionToTransactionEntity(Transaction transaction){
        return TransactionEntity.builder()
                .id(transaction.getId().getValue())
                .receiverAccountId(transaction.getReceiverAccountId().getValue())
                .senderAccountId(transaction.getSenderAccountId().getValue())
                .amount(transaction.getMoney().getAmount())
                .currency(transaction.getMoney().getCurrency())
                .transactionStatus(transaction.getStatus())
                .createdAt(transaction.getInitiatedAt())
                .completedAt(transaction.getCompletedAt())
                .failureReason(transaction.getFailureReason() != null ? transaction.getFailureReason().getReason() : null)
                .build();
    }


    public Transaction transactionEntityToTransaction(TransactionEntity transactionEntity){
        return Transaction.builder()
                .withId(new TransactionId(transactionEntity.getId()))
                .withReceiverAccountId(new AccountId(transactionEntity.getReceiverAccountId()))
                .withSenderAccountId(new AccountId(transactionEntity.getSenderAccountId()))
                .withMoney(new Money(transactionEntity.getAmount(),transactionEntity.getCurrency()))
                .withStatus(transactionEntity.getTransactionStatus())
                .withInitiatedAt(transactionEntity.getCreatedAt())
                .withCompletedAt(transactionEntity.getCompletedAt())
                .withFailureReason(new FailureReason(transactionEntity.getFailureReason() != null ? transactionEntity.getFailureReason() : null))
                .build();
    }
}
