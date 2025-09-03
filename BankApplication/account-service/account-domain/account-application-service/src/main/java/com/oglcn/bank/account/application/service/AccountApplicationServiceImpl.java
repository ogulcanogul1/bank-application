package com.oglcn.bank.account.application.service;

import com.oglcn.bank.account.application.service.dto.AccountDto;
import com.oglcn.bank.account.application.service.dto.CreateAccountRequest;
import com.oglcn.bank.account.application.service.dto.CreateAccountResponse;
import com.oglcn.bank.account.application.service.feignclient.CustomerFeignClient;
import com.oglcn.bank.account.application.service.handler.*;
import com.oglcn.bank.account.application.service.ports.input.AccountApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountApplicationServiceImpl implements AccountApplicationService {

    private final CreateAccountHandler createAccountHandler;
    private final AccountActivationServiceHandler accountActivationServiceHandler;
    private final AccountClosedServiceHandler accountClosedServiceHandler;
    private final AccountInactivationServiceHandler accountInactivationServiceHandler;
    private final GetAccountByIdHandler getAccountByIdHandler;


    private final CustomerFeignClient customerFeignClient;

    @Override
    public CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest) {
        return createAccountHandler.handle(createAccountRequest);
    }

    @Override
    public AccountDto getAccountById(UUID accountId) {
        return getAccountByIdHandler.handle(accountId);
    }

    @Override
    public AccountDto accountActivateProcess(UUID accountId) {
        return accountActivationServiceHandler.handle(accountId);
    }

    @Override
    public AccountDto accountInactivateProcess(UUID accountId) {
        return accountInactivationServiceHandler.handle(accountId);
    }

    @Override
    public AccountDto accountClosedProcess(UUID accountId) {
        return accountClosedServiceHandler.handle(accountId);
    }
}
