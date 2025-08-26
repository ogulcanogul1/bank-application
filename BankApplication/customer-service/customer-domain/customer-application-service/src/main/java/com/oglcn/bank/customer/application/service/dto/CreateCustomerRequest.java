package com.oglcn.bank.customer.application.service.dto;

import com.oglcn.bank.customer.domain.core.entity.Address;
import com.oglcn.bank.customer.domain.core.entity.ContactInformation;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateCustomerRequest {

    @NotNull
    private String firstName;

    @NotNull
    private String lastName;

    @NotNull
    private Address address;

    @NotNull
    private ContactInformation contactInformation;

}
