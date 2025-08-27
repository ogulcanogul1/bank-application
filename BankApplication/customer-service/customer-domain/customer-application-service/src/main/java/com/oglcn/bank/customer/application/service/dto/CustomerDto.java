package com.oglcn.bank.customer.application.service.dto;

import com.oglcn.bank.customer.domain.core.entity.Address;
import com.oglcn.bank.customer.domain.core.entity.ContactInformation;
import com.oglcn.bank.valueobject.CustomerStatus;

import java.time.ZonedDateTime;


public record CustomerDto(String firstName,
                          String lastName,
                          Address address,
                          ContactInformation contactInformation,
                          ZonedDateTime createdAt,
                          CustomerStatus customerStatus) {


}
