package com.oglcn.bank.transaction.application.service.port.handler;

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
    public CreateTransactionResponse handle(CreateTransactionRequest request) {
        Transaction transaction = transactionDataMapper.createTransactionRequestToTransactionDto(request);
        transaction.initializeTransaction();
        Transaction savedTransaction = transactionRepository.saveTransaction(transaction);
        return new CreateTransactionResponse(savedTransaction.getId().getValue());
    }
}
