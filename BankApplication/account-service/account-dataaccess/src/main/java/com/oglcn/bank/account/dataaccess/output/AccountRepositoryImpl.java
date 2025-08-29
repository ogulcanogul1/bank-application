package com.oglcn.bank.account.dataaccess.output;

import com.oglcn.bank.account.application.domain.core.entity.Account;
import com.oglcn.bank.account.application.service.ports.output.AccountRepository;
import com.oglcn.bank.account.dataaccess.entity.AccountEntity;
import com.oglcn.bank.account.dataaccess.mapper.AccountDataAccessMapper;
import com.oglcn.bank.account.dataaccess.repository.AccountJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class AccountRepositoryImpl implements AccountRepository {

    private final AccountJpaRepository accountJpaRepository;
    private final AccountDataAccessMapper accountDataAccessMapper;

    @Override
    public Account save(Account account) {
        AccountEntity accountEntity = accountDataAccessMapper.accountToAccountEntity(account);
        accountEntity = accountJpaRepository.save(accountEntity);
        return accountDataAccessMapper.accountEntityToAccount(accountEntity);
    }

    @Override
    public Optional<Account> findById(UUID accountId) {
        Optional<AccountEntity> accountEntity = accountJpaRepository.findById(accountId);

        if(!accountEntity.isPresent()){
            return Optional.empty();
        }

        return Optional.ofNullable(accountDataAccessMapper.accountEntityToAccount(accountEntity.get()));
    }

    @Override
    public boolean existsByAccountNumber(String accountNumber) {
        return accountJpaRepository.existsByAccountNumber(accountNumber);
    }

    @Override
    public Optional<Account> findByIdWithHistories(UUID accountId) {
        Optional<AccountEntity> accountEntityOptional = accountJpaRepository.findByIdWithHistories(accountId);
        return Optional.ofNullable(accountDataAccessMapper.accountEntityToAccount(accountEntityOptional.get()));
    }
}
