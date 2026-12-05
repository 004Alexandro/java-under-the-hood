package io.github.alexandro.block01;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashSet;
import java.util.List;

import org.junit.jupiter.api.Test;

class PhoneNumberTest {

    @Test
    void normalizesDifferentFormatsToSameValue() {
        assertThat(PhoneNumber.of("+380 67 123 45 67").value()).isEqualTo("+380671234567");
        assertThat(PhoneNumber.of("067-123-45-67").value()).isEqualTo("+380671234567");
        assertThat(PhoneNumber.of("(067) 123 45 67").value()).isEqualTo("+380671234567");
        assertThat(PhoneNumber.of("380671234567").value()).isEqualTo("+380671234567");
        assertThat(PhoneNumber.of("8 067 123 45 67").value()).isEqualTo("+380671234567");
    }

    @Test
    void rejectsBlankInput() {
        assertThatThrownBy(() -> PhoneNumber.of("")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PhoneNumber.of("    ")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsLetters() {
        assertThatThrownBy(() -> PhoneNumber.of("asdb")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PhoneNumber.of("067-ABC-45-67")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsWrongNumberOfDigits() {
        assertThatThrownBy(() -> PhoneNumber.of("12345")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void sameNumberInDifferentFormatsIsEqualWithSameHashCode() {
        PhoneNumber phoneNumberFormat1 = PhoneNumber.of("+380 67 123 45 67");
        PhoneNumber phoneNumberFormat2 = PhoneNumber.of("067-123-45-67");
        assertThat(phoneNumberFormat1).isEqualTo(phoneNumberFormat2);
    }

    @Test
    void differentNumbersAreNotEqual() {
        assertThat(PhoneNumber.of("+380 67 123 45 67")).isNotEqualTo(PhoneNumber.of("067-123-45-68"));
    }

    @Test
    void isNotEqualToNullOrToItsStringValue() {

    }

    @Test
    void deduplicatesInHashSet() {
    }

    @Test
    void toStringMasksMiddleDigits() {

    }
}
