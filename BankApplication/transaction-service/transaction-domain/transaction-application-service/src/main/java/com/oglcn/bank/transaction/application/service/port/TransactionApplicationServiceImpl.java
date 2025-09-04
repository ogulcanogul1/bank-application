package com.oglcn.bank.transaction.application.service.port;

import com.oglcn.bank.transaction.application.service.port.dto.*;
import com.oglcn.bank.transaction.application.service.port.handler.CreateTransactionHandler;
import com.oglcn.bank.transaction.application.service.port.handler.GetTransactionByIdHandler;
import com.oglcn.bank.transaction.application.service.port.handler.ReversedTransactionHandler;
import com.oglcn.bank.transaction.application.service.port.input.TransactionApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionApplicationServiceImpl implements TransactionApplicationService {
    private final CreateTransactionHandler createTransactionHandler;
    private final GetTransactionByIdHandler getTransactionByIdHandler;
    private final ReversedTransactionHandler reversedTransactionHandler;

    @Override
    public CreateTransactionResponse createTransaction(CreateTransactionRequest request,String correlationId) {
        return createTransactionHandler.handle(request,correlationId);
    }

    @Override
    public TransactionDto getTransactionById(UUID transactionId) {
        return getTransactionByIdHandler.handle(transactionId);
    }

    @Override
    public ReversedTransactionResponse reversedTransaction(UUID transactionId,String correlationId) {
        return reversedTransactionHandler.handle(transactionId,correlationId);
    }
}
