package com.oglcn.bank.transaction.application.service.port.handler;

import com.oglcn.bank.transaction.application.service.port.dto.TransactionDto;
import com.oglcn.bank.transaction.application.service.port.mapper.TransactionDataMapper;
import com.oglcn.bank.transaction.application.service.port.output.TransactionRepository;
import com.oglcn.bank.transaction.domain.core.entity.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GetTransactionByIdHandler {

    private final TransactionRepository transactionRepository;
    private final TransactionDataMapper transactionDataMapper;

    public TransactionDto handle(UUID transactionId){
        Transaction transaction = transactionRepository.getTransactionById(transactionId);
        return transactionDataMapper.transactionToTransactionDto(transaction);
    }
}
