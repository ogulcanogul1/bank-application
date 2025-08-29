package com.oglcn.bank.transaction.application.service.port;

import com.oglcn.bank.transaction.application.service.port.dto.CreateTransactionRequest;
import com.oglcn.bank.transaction.application.service.port.dto.CreateTransactionResponse;
import com.oglcn.bank.transaction.application.service.port.handler.CreateTransactionHandler;
import com.oglcn.bank.transaction.application.service.port.input.TransactionApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionApplicationServiceImpl implements TransactionApplicationService {
    private final CreateTransactionHandler createTransactionHandler;
    @Override
    public CreateTransactionResponse createTransaction(CreateTransactionRequest request) {
        return createTransactionHandler.handle(request);
    }
}
