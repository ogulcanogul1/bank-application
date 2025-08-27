package com.oglcn.bank.customer.dataaccess.customer.entity;

import com.oglcn.bank.customer.domain.core.entity.Address;
import com.oglcn.bank.customer.domain.core.entity.ContactInformation;
import com.oglcn.bank.valueobject.CustomerStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "customers")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerEntity {

    @Id
    private UUID id;

    private String firstName;
    private String lastName;

    @Embedded
    private Address address;

    @Embedded
    private ContactInformation contactInformation;

    private ZonedDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private CustomerStatus customerStatus;
}
