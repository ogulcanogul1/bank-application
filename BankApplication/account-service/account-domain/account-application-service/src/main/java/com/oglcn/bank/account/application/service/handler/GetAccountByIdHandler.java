package com.oglcn.bank.account.application.service.handler;

import com.oglcn.bank.account.application.domain.core.entity.Account;
import com.oglcn.bank.account.application.service.dto.AccountDto;
import com.oglcn.bank.account.application.service.mapper.AccountDataMapper;
import com.oglcn.bank.account.application.service.ports.output.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GetAccountByIdHandler {
    private final AccountRepository accountRepository;
    private final AccountDataMapper accountDataMapper;
    public AccountDto handle(UUID accountId) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("account not found"));

        return accountDataMapper.accountToAccountDto(account);
    }
}
