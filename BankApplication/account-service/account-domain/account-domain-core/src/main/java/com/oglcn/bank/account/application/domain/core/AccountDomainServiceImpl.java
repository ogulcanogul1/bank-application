package com.oglcn.bank.account.application.domain.core;

import com.oglcn.bank.account.application.domain.core.entity.Account;
import com.oglcn.bank.account.application.domain.core.exception.ValidationException;

public class AccountDomainServiceImpl implements AccountDomainService {
    @Override
    public void initializeAccount(Account account) {
        account.initialiazeAccount();

    }


}
