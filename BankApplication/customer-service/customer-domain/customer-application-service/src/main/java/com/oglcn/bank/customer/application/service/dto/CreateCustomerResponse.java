package com.oglcn.bank.customer.application.service.dto;

import com.oglcn.bank.valueobject.CustomerId;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter @Setter
public class CreateCustomerResponse {
    private CustomerId customerId;

    public CreateCustomerResponse(CustomerId customerId) {
        this.customerId = customerId;
    }
}
