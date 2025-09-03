package com.oglcn.bank.customer.application.rest;

import com.oglcn.bank.customer.application.service.dto.*;
import com.oglcn.bank.customer.application.service.ports.input.service.CustomerApplicationService;
import com.oglcn.bank.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    @Value("${api.message}")
    private String activeProfile;

    private final CustomerApplicationService customerApplicationService;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateCustomerResponse>> createCustomer(
            @Valid @RequestBody CreateCustomerRequest createCustomerRequest) {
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

    @GetMapping("/phoneNumber/{phoneNumber}")
    public ResponseEntity<ApiResponse<CustomerDto>> getCustomerByPhone(@PathVariable String phoneNumber) {
        CustomerDto customerDto = customerApplicationService.getCustomerByPhone(phoneNumber);
        ApiResponse<CustomerDto> response = ApiResponse.success(customerDto,"Customer found successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<ApiResponse<UpdateCustomerResponse>> updateCustomer(@PathVariable UUID customerId, @Valid @RequestBody UpdateCustomerRequest updateRequest) {

        UpdateCustomerResponse customerResponse = customerApplicationService.updateCustomer(customerId,updateRequest);

        ApiResponse<UpdateCustomerResponse> response = ApiResponse.success(customerResponse,"Customer updated successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping(value = "isCustomerExists/{customerId}",consumes ="application/json" )
    ResponseEntity<ApiResponse<Boolean>> isCustomerExists(@PathVariable UUID customerId) {
        boolean control = customerApplicationService.isCustomerExists(customerId);
        ApiResponse<Boolean> response = ApiResponse.success(control,"Customer is found:" + control);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @GetMapping("/getActiveProfile")
    public String getActiveProfile(){
        return activeProfile;
    }
}
