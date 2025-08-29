package com.oglcn.bank.account.dataaccess.entity;

import com.oglcn.bank.account.application.domain.core.entity.AccountStatusHistory;
import com.oglcn.bank.valueobject.AccountStatus;
import com.oglcn.bank.valueobject.AccountType;
import com.oglcn.bank.valueobject.Currency;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountEntity {
    @Id
    private UUID id;

    private UUID customerId;
    private String accountNumber;
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private Currency currency;

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    List<AccountStatusHistoryEntity> accountStatusHistories = new ArrayList<>();

    public void addStatusHistory(List<AccountStatusHistory> requestAccountHistories){
        requestAccountHistories.forEach(accountStatusHistory -> {


            this.accountStatusHistories.add(new AccountStatusHistoryEntity(
                    accountStatusHistory.getId(),
                    accountStatusHistory.getAccountStatus(),
                    accountStatusHistory.getChangedAt(),
                    this));

        });
    }
}
