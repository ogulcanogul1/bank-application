package com.oglcn.bank.account.application.rest;

import com.oglcn.bank.account.application.service.dto.AccountDto;
import com.oglcn.bank.account.application.service.dto.CreateAccountRequest;
import com.oglcn.bank.account.application.service.dto.CreateAccountResponse;
import com.oglcn.bank.account.application.service.ports.input.AccountApplicationService;
import com.oglcn.bank.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    @Value("${api.message}")
    private String activeProfile;
    @Autowired
    private ApiProperties apiProperties;

    private final AccountApplicationService accountApplicationService;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateAccountResponse>> createAccount(
            @RequestBody CreateAccountRequest createAccountRequest) {
        CreateAccountResponse createAccountResponse = accountApplicationService.createAccount(createAccountRequest);
        ApiResponse<CreateAccountResponse> response = ApiResponse.success(createAccountResponse,"Account created successfully");
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<ApiResponse<AccountDto>> getAccountById(@PathVariable UUID accountId){

        AccountDto accountDto = accountApplicationService.getAccountById(accountId);

        ApiResponse<AccountDto> response = ApiResponse.success(accountDto,"Account retrieved successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/setActive/{accountId}")
    public ResponseEntity<ApiResponse<AccountDto>> setActiveAccount(@PathVariable UUID accountId){

        AccountDto accountDto = accountApplicationService.accountActivateProcess(accountId);

        ApiResponse<AccountDto> response = ApiResponse.success(accountDto,"Account activated successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/setInactive/{accountId}")
    public ResponseEntity<ApiResponse<AccountDto>> setInactiveAccount(@PathVariable UUID accountId){

        AccountDto accountDto = accountApplicationService.accountInactivateProcess(accountId);

        ApiResponse<AccountDto> response = ApiResponse.success(accountDto,"Account inactivated successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/setClosed/{accountId}")
    public ResponseEntity<ApiResponse<AccountDto>> setClosedAccount(@PathVariable UUID accountId){

        AccountDto accountDto = accountApplicationService.accountClosedProcess(accountId);

        ApiResponse<AccountDto> response = ApiResponse.success(accountDto,"Account closed successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getActiveProfile")
    public String getActiveProfile(){
        return apiProperties.getMessage();
    }
}
