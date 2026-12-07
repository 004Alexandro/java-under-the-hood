package io.github.alexandro.block01;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

public final class Money {

    private static final Currency UAH = Currency.getInstance("UAH");

    private final BigDecimal amount;
    private final Currency currency;

    private Money(BigDecimal amount, Currency currency) {
        Objects.requireNonNull(currency, "currency");

        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Amount must not be negative: " + amount);
        }

        try {
            this.amount = amount.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Amount must have at most 2 decimal places: " + amount, e);
        }
        this.currency = currency;
    }

    public static Money of(String amount, Currency currency) {
        return new Money(new BigDecimal(amount), currency);
    }

    public static Money uah(String amount) {
        return of(amount, UAH);
    }

    public Money plus(Money other) {

        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("Cannot add " + other.currency + " to " + currency);
        }

        BigDecimal sum = amount.add(other.amount);

        return new Money(sum, currency);
    }

    public Money percent(int percent) {
        BigDecimal percentValue = BigDecimal.valueOf(percent);
        BigDecimal hundred = BigDecimal.valueOf(100);

        BigDecimal result = this.amount
                .multiply(percentValue)
                .divide(hundred, 2, RoundingMode.HALF_UP);

        return new Money(result, this.currency);
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Money money = (Money) object;
        return Objects.equals(amount, money.amount) && Objects.equals(currency, money.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, currency);
    }

    @Override
    public String toString() {
        return amount + " " + currency;
    }
}
