package com.oglcn.bank.transaction.application.service.port.handler;

import com.oglcn.bank.payload.transaction.event.TransactionCreatedEvent;
import com.oglcn.bank.publisher.event.transaction.TransactionCreatedEventPublisher;
import com.oglcn.bank.transaction.application.service.port.dto.CreateTransactionRequest;
import com.oglcn.bank.transaction.application.service.port.dto.CreateTransactionResponse;
import com.oglcn.bank.transaction.application.service.port.mapper.TransactionDataMapper;
import com.oglcn.bank.transaction.application.service.port.output.TransactionRepository;
import com.oglcn.bank.transaction.domain.core.entity.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateTransactionHandler {

    private final TransactionRepository transactionRepository;
    private final TransactionDataMapper transactionDataMapper;
    private final TransactionCreatedEventPublisher transactionCreatedEventPublisher;

    public CreateTransactionResponse handle(CreateTransactionRequest request) {
        Transaction transaction = transactionDataMapper.createTransactionRequestToTransaction(request);
        transaction.initializeTransaction();


        Transaction savedTransaction = transactionRepository.saveTransaction(transaction);

        transactionCreatedEventPublisher.publish(new TransactionCreatedEvent(
                savedTransaction.getId().getValue(),
                savedTransaction.getSenderAccountId().getValue(),
                savedTransaction.getReceiverAccountId().getValue(),
                savedTransaction.getMoney().getAmount(),
                savedTransaction.getMoney().getCurrency()
        ));
        return new CreateTransactionResponse(savedTransaction.getId().getValue());
    }
}
