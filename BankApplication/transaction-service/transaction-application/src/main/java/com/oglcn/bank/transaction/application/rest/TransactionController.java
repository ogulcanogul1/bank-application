package com.oglcn.bank.transaction.application.rest;

import com.oglcn.bank.response.ApiResponse;
import com.oglcn.bank.transaction.application.service.port.dto.CreateTransactionRequest;
import com.oglcn.bank.transaction.application.service.port.dto.CreateTransactionResponse;
import com.oglcn.bank.transaction.application.service.port.dto.ReversedTransactionResponse;
import com.oglcn.bank.transaction.application.service.port.dto.TransactionDto;
import com.oglcn.bank.transaction.application.service.port.input.TransactionApplicationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class TransactionController {

    private static final Logger log = LoggerFactory.getLogger(TransactionController.class);

    @Value("${api.message}")
    private String activeProfile;

    private final TransactionApplicationService transactionApplicationService;

    @Autowired
    public TransactionController(TransactionApplicationService transactionApplicationService) {
        this.transactionApplicationService = transactionApplicationService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CreateTransactionResponse>> createTransaction(
           @RequestBody CreateTransactionRequest createTransactionRequest
    ){
        String correlationId = MDC.get("correlationId");
        CreateTransactionResponse createTransactionResponse = transactionApplicationService.createTransaction(createTransactionRequest,correlationId);
        ApiResponse<CreateTransactionResponse> response = ApiResponse.success(createTransactionResponse,"Transaction created successfuly!");

        log.info("Transaction created successfuly!");

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<ApiResponse<TransactionDto>> getTransactionById(
            @PathVariable UUID transactionId){
        TransactionDto transactionDto = transactionApplicationService.getTransactionById(transactionId);

        ApiResponse<TransactionDto> response = ApiResponse.success(transactionDto,"Transaction get successfuly!");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/{transactionId}")
    public ResponseEntity<ApiResponse<ReversedTransactionResponse>> reversedTransactionUpdate(
            @PathVariable UUID transactionId
    ){
        String correlationId = MDC.get("correlationId");
        ReversedTransactionResponse reversedTransactionResponse = transactionApplicationService.reversedTransaction(transactionId,correlationId);


        ApiResponse<ReversedTransactionResponse> response = ApiResponse.success(reversedTransactionResponse,"reversedTransactionUpdate successfuly!");

        log.info("Transaction created successfuly! correlation id:" + correlationId);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getActiveProfile")
    public String getActiveProfile(){
        return activeProfile;
    }
}
