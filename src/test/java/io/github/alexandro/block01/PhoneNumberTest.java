package io.github.alexandro.block01;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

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
}
