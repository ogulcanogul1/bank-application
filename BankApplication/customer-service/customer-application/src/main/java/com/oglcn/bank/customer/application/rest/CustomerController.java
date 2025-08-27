package com.oglcn.bank.customer.application.rest;

import com.oglcn.bank.customer.application.service.dto.CreateCustomerRequest;
import com.oglcn.bank.customer.application.service.dto.CreateCustomerResponse;
import com.oglcn.bank.customer.application.service.dto.CustomerDto;
import com.oglcn.bank.customer.application.service.ports.input.service.CustomerApplicationService;
import com.oglcn.bank.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerApplicationService customerApplicationService;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateCustomerResponse>> createCustomer(
            @RequestBody CreateCustomerRequest createCustomerRequest) {
        CreateCustomerResponse createCustomerResponse = customerApplicationService.createCustomer(createCustomerRequest);
        ApiResponse<CreateCustomerResponse> response = ApiResponse.success(createCustomerResponse,
                "Customer created successfully");
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<ApiResponse<CustomerDto>> getCustomerById(@PathVariable UUID customerId) {
        CustomerDto customerDto =  customerApplicationService.getCustomerById(customerId);

        ApiResponse<CustomerDto> response = ApiResponse.success(customerDto, "Customer found successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<CustomerDto>> getCustomerByEmail(@PathVariable String email) {
        CustomerDto customerDto = customerApplicationService.getCustomerByEmail(email);
        ApiResponse<CustomerDto> response = ApiResponse.success(customerDto,"Customer found successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
