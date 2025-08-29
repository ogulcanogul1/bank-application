package com.oglcn.bank.account.application.service.ports.input;

import com.oglcn.bank.account.application.service.dto.AccountDto;
import com.oglcn.bank.account.application.service.dto.CreateAccountRequest;
import com.oglcn.bank.account.application.service.dto.CreateAccountResponse;

import java.util.UUID;

public interface AccountApplicationService {

    CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest);
    AccountDto getAccountById(UUID accountId);
    AccountDto accountActivateProcess(UUID accountId);
    AccountDto accountInactivateProcess(UUID accountId);
    AccountDto accountClosedProcess(UUID accountId);
}
