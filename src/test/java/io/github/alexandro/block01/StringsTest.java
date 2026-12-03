package io.github.alexandro.block01;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Locale;

import org.junit.jupiter.api.Test;

class StringsTest {

    @Test
    void stringMethodsReturnNewStringAndKeepOriginal() {
        String originalString = "originalString";
        String replacementString = originalString.replace(originalString, "replacementString");
        String uppercaseString = originalString.toUpperCase(Locale.ROOT);

        assertThat(originalString).isEqualTo("originalString");
        assertThat(replacementString).isEqualTo("replacementString");
        assertThat(uppercaseString).isEqualTo("ORIGINALSTRING");
    }

    @Test
    void equalLiteralsShareOneInstanceFromPool() {
        String firstString = "String";
        String secondString = "String";

        assertThat(firstString).isSameAs(secondString);
    }

    @Test
    void newStringCreatesSeparateObjectButInternReturnsPooled() {
        String string = "separateString";
        String separateString = new String("separateString");
        String stringAfterIntern = separateString.intern();

        assertThat(separateString).isEqualTo(string);
        assertThat(separateString).isNotSameAs(string);
        assertThat(string).isSameAs(stringAfterIntern);

    }

    @Test
    void compileTimeConstantsAreConcatenatedByCompiler() {
        final String a = "a";
        String b = "b";
        String simpleConcat = "a" + "b";
        String constantsConcat = a + "b";
        String notConstantsConcat = "a" + b;

        assertThat(simpleConcat).isSameAs(constantsConcat);
        assertThat(simpleConcat).isSameAs("ab");
        assertThat(notConstantsConcat).isEqualTo("ab");
        assertThat(notConstantsConcat).isNotSameAs("ab");

    }

    @Test
    void lengthCountsUtf16CharsNotCharacters() {
        String stringWithEmoji = "Vlada 💅";

        assertThat(stringWithEmoji.length()).isEqualTo(8);
        assertThat(stringWithEmoji.codePointCount(0, stringWithEmoji.length())).isEqualTo(7);
    }

    @Test
    void toLowerCaseDependsOnLocale() {
        String title = "TITLE";

        assertThat(title.toLowerCase(Locale.of("tr", "TR"))).isNotEqualTo("title");
        assertThat(title.toLowerCase(Locale.ROOT)).isEqualTo("title");
    }
}
