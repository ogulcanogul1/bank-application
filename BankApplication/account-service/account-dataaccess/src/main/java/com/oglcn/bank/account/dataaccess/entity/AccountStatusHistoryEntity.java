package com.oglcn.bank.account.dataaccess.entity;

import com.oglcn.bank.valueobject.AccountStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.ZonedDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountStatusHistoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private AccountStatus status;
    private ZonedDateTime changedAt;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private AccountEntity account;


    public AccountStatusHistoryEntity(Integer id,AccountStatus status , ZonedDateTime date){
        this.id = id;
        this.status = status;
        this.changedAt = date;
    }

    public void setAccount(AccountEntity account) {
        if(this.account != null){
            throw new IllegalArgumentException("Account already exists");
        }
        this.account = account;
    }
}
/*
private ZonedDateTime openingDate;
    private ZonedDateTime inactiveDate;
    private ZonedDateTime closingDate;

*/