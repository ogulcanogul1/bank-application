package com.oglcn.bank.account.application.domain.core.valueobject;

import com.oglcn.bank.account.application.domain.core.exception.ValidationException;
import com.oglcn.bank.valueobject.Currency;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Money {

    public static final Money ZERO_TRY = new Money(BigDecimal.ZERO, Currency.TRY);
    public static final Money ZERO_EUR = new Money(BigDecimal.ZERO, Currency.EUR);
    public static final Money ZERO_USD = new Money(BigDecimal.ZERO, Currency.USD);

    private final BigDecimal amount;
    private final Currency currency;

    public Money(BigDecimal amount, Currency currency) {
        validateCurrency(currency);
        validateAmount(amount);
        this.amount = setScale(amount); // Burada setScale uyguluyoruz
        this.currency = currency;
    }


    private void validateCurrency(Currency currency){
        if(currency == null){
            throw new ValidationException("Currency is null");
        }
    }
    private void validateAmount(BigDecimal amount){
        if(amount == null){
            throw new ValidationException("Amount is null");
        }
        boolean control = amount.compareTo(BigDecimal.ZERO) >= 0;
        if(!control){
            throw new ValidationException("Amount must have positive value");
        }
    }


    public boolean isGreaterThanZero() {
        return this.amount != null && this.amount.compareTo(BigDecimal.ZERO) > 0;
    }



    public Money add(Money money) {
        validateCurrency(money);
        return new Money(setScale(this.amount.add(money.amount)), this.currency);
    }

    public Money subtract(Money money) {
        validateCurrency(money);
        return new Money(setScale(this.amount.subtract(money.amount)), this.currency);
    }

    public Money multiply(int multiplier) {
        return new Money(setScale(this.amount.multiply(BigDecimal.valueOf(multiplier))), this.currency);
    }

    public static Money ofTRY(BigDecimal amount) {
        return new Money(amount, Currency.TRY);
    }

    public static Money ofEUR(BigDecimal amount) {
        return new Money(amount, Currency.EUR);
    }

    public static Money ofUSD(BigDecimal amount) {
        return new Money(amount, Currency.USD);
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Currency getCurrency() {
        return currency;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money)) return false;
        Money money = (Money) o;
        return Objects.equals(amount, money.amount) && currency == money.currency;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, currency);
    }

    private BigDecimal setScale(BigDecimal input) {
        return input.setScale(2, RoundingMode.HALF_EVEN); // Parasal değerlerde en güvenli yaklaşım
    }

    private void validateCurrency(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Para birimleri aynı değil: " + this.currency + " vs " + other.currency);
        }
    }
}
