package com.oglcn.bank.transaction.dataaccess.port.output;

import com.oglcn.bank.transaction.application.service.port.output.TransactionRepository;
import com.oglcn.bank.transaction.dataaccess.entity.TransactionEntity;
import com.oglcn.bank.transaction.dataaccess.mapper.TransactionDataAccessMapper;
import com.oglcn.bank.transaction.dataaccess.repository.TransactionJpaRepository;
import com.oglcn.bank.transaction.domain.core.entity.Transaction;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class TransactionRepositoryImpl implements TransactionRepository {

    private final TransactionJpaRepository transactionJpaRepository;
    private final TransactionDataAccessMapper transactionDataAccessMapper;
    @Override
    public Transaction saveTransaction(Transaction transaction) {
        TransactionEntity transactionEntity = transactionDataAccessMapper.transactionToTransactionEntity(transaction);
        TransactionEntity savedTransactionEntity = transactionJpaRepository.save(transactionEntity);

        return transactionDataAccessMapper.transactionEntityToTransaction(savedTransactionEntity);
    }
}
