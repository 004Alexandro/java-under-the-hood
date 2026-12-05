package io.github.alexandro.block01;

import java.util.Objects;

public final class PhoneNumber {

    private final String value;

    public static PhoneNumber of(String raw) {

        Objects.requireNonNull(raw, "raw must not be null");

        char[] symbols = raw.toCharArray();
        StringBuilder numbers = new StringBuilder();
        for (char el : symbols) {
            if (Character.isDigit(el)) {
                numbers.append(el);
            } else if (el == '-' || el == '(' || el == ')' || el == '+' || el == ' ') {
                continue;
            } else {
                throw new IllegalArgumentException("Invalid character in phone number");
            }
        }

        String digits = numbers.toString();
        if (digits.length() == 12 && digits.startsWith("380")) {
            return new PhoneNumber("+" + digits);
        } else if (digits.length() == 11 && digits.startsWith("80")) {
            return new PhoneNumber("+3" + digits);
        } else if (digits.length() == 10 && digits.startsWith("0")) {
            return new PhoneNumber("+38" + digits);
        } else {
            throw new IllegalArgumentException("Invalid phone format, expected 380XXXXXXXXX, 80XXXXXXXXX or 0XXXXXXXXX");
        }

    }

    private PhoneNumber(String phone) {
        this.value = phone;
    }

    public String value() {
        return value;
    }

    @Override
    public String toString() {
        String visibleStart = value.substring(0, 6);
        String visibleEnd = value.substring(value.length() - 2);
        String mask = "*".repeat(value.length() - visibleStart.length() - visibleEnd.length());
        return visibleStart + mask + visibleEnd;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PhoneNumber that = (PhoneNumber) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
