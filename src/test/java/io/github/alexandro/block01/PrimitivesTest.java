package io.github.alexandro.block01;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class PrimitivesTest {
    @Test
    void assignmentCopiesValueOrReference() {
        int[] firstArray = {1, 2, 3};
        int[] secondArray = firstArray;
        secondArray[0] = 100;

        int firstValue = 5;
        int secondValue = firstValue;
        secondValue = 50;

        assertThat(firstArray[0]).isEqualTo(100);
        assertThat(firstValue).isEqualTo(5);
        assertThat(secondValue).isEqualTo(50);

    }

    @Test
    void intMultiplicationOverflowsBeforeWideningToLong() {
        long microsPerDayWithoutCast = 24 * 60 * 60 * 1000 * 1000; //integer multiplication implicitly cast to long

        long millisPerDay = 24 * 60 * 60 * 1000;
        long resultWithoutCast = microsPerDayWithoutCast / millisPerDay;

        long microsPerDayCorrectWithCast = 24L * 60 * 60 * 1000 * 1000;
        long resultWithCast = microsPerDayCorrectWithCast / millisPerDay;

        assertThat(resultWithoutCast).isEqualTo(5);
        assertThat(resultWithCast).isEqualTo(1000);
    }

    @Test
    void narrowingConversionsLoseData() {
        byte byteWithCast = (byte) 200;
        int intWithCast = (int) 3.99;
        short shortValue = 10;
        shortValue += 70_000; //Implicit cast from 'int' to 'short' in compound assignment can be lossy

        assertThat(byteWithCast).isEqualTo((byte) -56);
        assertThat(intWithCast).isEqualTo(3);
        assertThat(shortValue).isEqualTo((short) 4474);

    }

    @Test
    void intOverflowWrapsAroundSilently() {
        int maxValuePlusOne = Integer.MAX_VALUE + 1; //Numeric overflow in expression

        assertThat(maxValuePlusOne).isEqualTo(Integer.MIN_VALUE);
    }

    @Test
    void addExactThrowsOnOverflow() {
        assertThatThrownBy(() -> Math.addExact(Integer.MAX_VALUE, 1))
                .isInstanceOf(ArithmeticException.class)
                .hasMessageContaining("overflow");

    }

    @Test
    void doubleCannotRepresentDecimalFractionsExactly() {
        double firstValue = 0.1;
        double secondValue = 0.2;
        double resultDouble = firstValue + secondValue;

        BigDecimal firstValueBigDecimal = BigDecimal.valueOf(0.1);
        BigDecimal secondValueBigDecimal = BigDecimal.valueOf(0.2);
        BigDecimal resultBigDecimal = firstValueBigDecimal.add(secondValueBigDecimal);

        assertThat(resultDouble).isNotEqualTo(0.3);
        assertThat(resultBigDecimal).isEqualByComparingTo(BigDecimal.valueOf(0.3));
    }
}
