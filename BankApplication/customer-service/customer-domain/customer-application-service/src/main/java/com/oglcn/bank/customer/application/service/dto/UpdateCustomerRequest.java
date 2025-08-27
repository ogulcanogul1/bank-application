package com.oglcn.bank.customer.application.service.dto;

import com.oglcn.bank.customer.domain.core.entity.Address;
import com.oglcn.bank.customer.domain.core.entity.ContactInformation;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UpdateCustomerRequest {
    private ContactInformation contactInformation;
    private Address address;

}
