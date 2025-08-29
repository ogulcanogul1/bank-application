package com.oglcn.bank.transaction.application.rest;

import com.oglcn.bank.response.ApiResponse;
import com.oglcn.bank.transaction.application.service.port.dto.CreateTransactionRequest;
import com.oglcn.bank.transaction.application.service.port.dto.CreateTransactionResponse;
import com.oglcn.bank.transaction.application.service.port.dto.TransactionDto;
import com.oglcn.bank.transaction.application.service.port.input.TransactionApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

    private TransactionApplicationService transactionApplicationService;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateTransactionResponse>> createTransaction(
            CreateTransactionRequest createTransactionRequest
    ){
        CreateTransactionResponse createTransactionResponse = transactionApplicationService.createTransaction(createTransactionRequest);

        ApiResponse<CreateTransactionResponse> response = ApiResponse.success(createTransactionResponse,"Transaction created successfuly!");

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/${transactionId}")
    public ResponseEntity<ApiResponse<TransactionDto>> getTransactionById(UUID transactionId){
        return null;
    }
}
