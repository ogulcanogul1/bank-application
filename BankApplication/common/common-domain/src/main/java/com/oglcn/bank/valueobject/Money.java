package com.oglcn.bank.valueobject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Money {

    public static final Money ZERO = new Money(BigDecimal.ZERO,Currency.TRY);

    private final BigDecimal amount;
    private final Currency currency;

    public boolean isGreaterThanZero() {
        return this.amount != null && this.amount.compareTo(BigDecimal.ZERO) > 0;
    }

    public Money add(Money money) {
        return new Money(this.amount.add(money.getAmount()),this.currency);
    }

    public Money subtract(Money money) {
        return new Money(this.amount.subtract(money.getAmount()),this.currency);
    }

    public Money multiply(int multiplier) {
        return new Money(this.amount.multiply(new BigDecimal(multiplier)),this.currency);
    }

    Money getMoneyTRY(BigDecimal amount) {
        return new Money(amount,Currency.TRY);
    }
    Money getMoneyEUR(BigDecimal amount, Currency currency) {
        return new Money(amount,Currency.EUR);
    }
    Money getMoneyUSD(BigDecimal amount) {
        return new Money(amount,Currency.USD);
    }



    public Money(BigDecimal amount,Currency currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public BigDecimal getAmount() {
        return amount;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Money money = (Money) o;
        return Objects.equals(amount, money.amount);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(amount);
    }

    private BigDecimal setScale(BigDecimal input) {
        return input.setScale(2, RoundingMode.HALF_EVEN);
    }
}
