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
        int phoneNumberHashcode1 = phoneNumberFormat1.hashCode();
        int phoneNumberHashcode2 = phoneNumberFormat1.hashCode();

        assertThat(phoneNumberFormat1).isEqualTo(phoneNumberFormat2);
        assertThat(phoneNumberHashcode1).isEqualTo(phoneNumberHashcode2);
    }

    @Test
    void differentNumbersAreNotEqual() {
        assertThat(PhoneNumber.of("+380 67 123 45 67")).isNotEqualTo(PhoneNumber.of("067-123-45-68"));
    }

    @Test
    void isNotEqualToNullOrToItsStringValue() {
        assertThat(PhoneNumber.of("+380 67 123 45 67")).isNotEqualTo(null);
        assertThat(PhoneNumber.of("+380 67 123 45 67")).isNotEqualTo("067-123-45-68");
    }

    @Test
    void deduplicatesInHashSet() {
        List<PhoneNumber> list = List.of(PhoneNumber.of("+380 67 123 45 67"), PhoneNumber.of("067-123-45-67"), PhoneNumber.of("(067) 123 45 67"), PhoneNumber.of("380671234567"));
        HashSet<PhoneNumber> hashSet = new HashSet<>(list);
        assertThat(hashSet.size()).isEqualTo(1);
        assertThat(hashSet.contains(PhoneNumber.of("8 067 123 45 67"))).isTrue();
    }

    @Test
    void toStringMasksMiddleDigits() {
        PhoneNumber phoneNumberTest1 = PhoneNumber.of("+380 67 123 45 67");
        PhoneNumber phoneNumberTest2 = PhoneNumber.of("067-123-45-67");

        assertThat(phoneNumberTest1).hasToString("+38067*****67");
        assertThat(phoneNumberTest2).hasToString("+38067*****67");
        assertThat(phoneNumberTest1.value()).isEqualTo("+380671234567");
        assertThat(phoneNumberTest2.value()).isEqualTo("+380671234567");

    }
}
