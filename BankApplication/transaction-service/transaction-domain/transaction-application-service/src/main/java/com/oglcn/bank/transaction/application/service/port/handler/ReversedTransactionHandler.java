package com.oglcn.bank.transaction.application.service.port.handler;

import com.oglcn.bank.payload.transaction.event.TransactionReversedEvent;
import com.oglcn.bank.publisher.event.transaction.TransactionReversedEventPublisher;
import com.oglcn.bank.transaction.application.service.port.dto.ReversedTransactionResponse;
import com.oglcn.bank.transaction.application.service.port.mapper.TransactionDataMapper;
import com.oglcn.bank.transaction.application.service.port.output.TransactionRepository;
import com.oglcn.bank.transaction.domain.core.entity.Transaction;
import com.oglcn.bank.transaction.domain.core.exception.TransactionException;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
public class ReversedTransactionHandler {

    private final TransactionRepository transactionRepository;
    private final TransactionDataMapper transactionDataMapper;

    private final TransactionReversedEventPublisher transactionReversedEventPublisher;

    public ReversedTransactionHandler(TransactionRepository transactionRepository, TransactionDataMapper transactionDataMapper, TransactionReversedEventPublisher transactionReversedEventPublisher) {
        this.transactionRepository = transactionRepository;
        this.transactionDataMapper = transactionDataMapper;
        this.transactionReversedEventPublisher = transactionReversedEventPublisher;
    }

    @Transactional
    public ReversedTransactionResponse handle(UUID transactionId,String correlationId) {

        Transaction transaction = transactionControl(transactionId);

       transaction.transactionStatusSetReservePending();

       Transaction savedTransaction = transactionRepository.saveTransaction(transaction);


        transactionReversedEventPublisher.publish(new TransactionReversedEvent(
                correlationId,
                savedTransaction.getId().getValue(),
            savedTransaction.getSenderAccountId().getValue(),
            savedTransaction.getReceiverAccountId().getValue(),
            savedTransaction.getMoney().getAmount(),
            savedTransaction.getMoney().getCurrency()
        ));

       return new ReversedTransactionResponse(
               savedTransaction.getSenderAccountId().getValue(),
               savedTransaction.getReceiverAccountId().getValue(),
               savedTransaction.getMoney().getAmount(),
               savedTransaction.getMoney().getCurrency()
               );
    }

    private Transaction transactionControl(UUID transactionId){
        Transaction transactionControl = transactionRepository.getTransactionById(transactionId);

        if(transactionControl==null){
            throw new TransactionException("Transaction with id "+transactionId +" not found");
        }

        return transactionControl;
    }
}
