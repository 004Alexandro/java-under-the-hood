package io.github.alexandro.block01;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Currency;

import org.junit.jupiter.api.Test;

class MoneyTest {

    @Test
    void normalizesScaleSoEqualAmountsAreEqual() {
        assertThat(Money.uah("500")).isEqualTo(Money.uah("500.00"));
        assertThat(Money.uah("500").hashCode()).isEqualTo(Money.uah("500.00").hashCode());
    }

    @Test
    void rejectsMoreThanTwoDecimalPlaces() {
        assertThatThrownBy(() -> Money.uah("10.005")).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Amount must have at most 2 decimal places: 10.005");
    }

    @Test
    void rejectsNegativeAmount() {
        assertThatThrownBy(() -> Money.uah("-1")).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Amount must not be negative: -1");
    }

    @Test
    void plusReturnsNewMoneyAndKeepsOriginal() {
        Currency currency = Currency.getInstance("UAH");
        Money firstMoney = Money.of("500", currency);
        Money secondMoney = Money.of("250", currency);
        Money expectedResult = Money.of("750", currency);

        assertThat(firstMoney.plus(secondMoney)).isEqualTo(expectedResult);
        assertThat(firstMoney).isEqualTo(Money.of("500", currency));
    }

    @Test
    void plusRejectsDifferentCurrencies() {
        Currency currencyUah = Currency.getInstance("UAH");
        Currency currencyEur = Currency.getInstance("EUR");
        Money firstMoney = Money.of("500", currencyUah);
        Money secondMoney = Money.of("250", currencyEur);

        assertThatThrownBy(() -> firstMoney.plus(secondMoney)).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Cannot add EUR to UAH");
    }

    @Test
    void percentRoundsHalfUpToKopiyky() {
        assertThat(Money.uah("199.99").percent(10)).isEqualTo(Money.uah("20"));
        assertThat(Money.uah("0.05").percent(50)).isEqualTo(Money.uah("0.03"));
    }

    @Test
    void toStringShowsAmountAndCurrency() {
        assertThat(Money.uah("500").toString()).isEqualTo("500.00 UAH");
        assertThat(Money.uah("199.9").toString()).isEqualTo("199.90 UAH");
    }

}
