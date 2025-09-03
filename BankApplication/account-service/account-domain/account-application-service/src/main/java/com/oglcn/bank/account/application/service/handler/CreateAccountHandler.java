package com.oglcn.bank.account.application.service.handler;

import com.oglcn.bank.account.application.domain.core.entity.Account;
import com.oglcn.bank.account.application.domain.core.valueobject.AccountNumber;
import com.oglcn.bank.account.application.service.dto.CreateAccountRequest;
import com.oglcn.bank.account.application.service.dto.CreateAccountResponse;
import com.oglcn.bank.account.application.service.feignclient.CustomerFeignClient;
import com.oglcn.bank.account.application.service.mapper.AccountDataMapper;
import com.oglcn.bank.account.application.service.ports.output.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
@RequiredArgsConstructor
public class CreateAccountHandler {

    private final AccountDataMapper accountDataMapper;
    private final AccountRepository accountRepository;
    private static final Random random = new Random();
    private final CustomerFeignClient customerFeignClient;

    // todo : Customer microservice'inde customer kontrol yap. Eğer customer yoksa işleme devam etme.

    public CreateAccountResponse handle(CreateAccountRequest createAccountRequest) {

        Boolean control = customerFeignClient.isCustomerExists(createAccountRequest.customerId()).getBody().getData();

        if(!control){
            throw new RuntimeException("Account not created successfuly! Customer not found!");
        }

        Account account = accountDataMapper.createAccountRequestToAccount(createAccountRequest);

        account.initialiazeAccount();

        String accountNumber = generateAccountNumber(account);

        account.assignAccountNumber(new AccountNumber(accountNumber));

        accountRepository.save(account);

        return new CreateAccountResponse(account.getCustomerId(),account.getId(),account.getAccountNumber().getValue());
    }

    private String generateAccountNumber(Account account) {

        String code;
        do {
            code = generateCode();
        } while (!AccountNumber.isValid(code) || accountRepository.existsByAccountNumber(code));


        return code;
    }

    private static String generateCode() {
        StringBuilder sb = new StringBuilder();
        for (int group = 0; group < 4; group++) {
            for (int i = 0; i < 4; i++) {
                sb.append(random.nextInt(10));
            }
            if (group < 3) {
                sb.append("-");
            }
        }
        return sb.toString();
    }
}
