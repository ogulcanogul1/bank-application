package com.oglcn.bank.transaction.application.service.port.input;

import com.oglcn.bank.transaction.application.service.port.dto.CreateTransactionRequest;
import com.oglcn.bank.transaction.application.service.port.dto.CreateTransactionResponse;

public interface TransactionApplicationService {

    CreateTransactionResponse createTransaction(CreateTransactionRequest request);

}
