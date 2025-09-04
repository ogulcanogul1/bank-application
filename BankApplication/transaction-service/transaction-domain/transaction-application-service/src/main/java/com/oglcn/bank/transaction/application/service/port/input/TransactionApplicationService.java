package com.oglcn.bank.transaction.application.service.port.input;

import com.oglcn.bank.transaction.application.service.port.dto.*;

import java.util.UUID;

public interface TransactionApplicationService {

    CreateTransactionResponse createTransaction(CreateTransactionRequest request,String correlationId);

    TransactionDto getTransactionById(UUID transactionId);

    ReversedTransactionResponse reversedTransaction(UUID transactionId,String correlationId);

}
