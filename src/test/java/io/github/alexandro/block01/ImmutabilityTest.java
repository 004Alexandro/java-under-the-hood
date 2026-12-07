package io.github.alexandro.block01;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

class ImmutabilityTest {

    @Test
    void finalReferenceDoesNotMakeListImmutable() {
        final List<String> list = new ArrayList<>(List.of("String1"));
        list.add("String2");
        assertThat(list).containsExactly("String1", "String2");
    }

    @Test
    void unmodifiableListSeesChangesButCopyOfDoesNot() {
        List<String> list = new ArrayList<>();
        list.add("String1");
        List<String> viewList = Collections.unmodifiableList(list);
        List<String> copyOfList = List.copyOf(list);
        list.add("String2");

        assertThat(list).containsExactly("String1", "String2");
        assertThat(viewList).containsExactly("String1", "String2");
        assertThat(copyOfList).containsExactly("String1");
        assertThatThrownBy(() -> viewList.add("String3")).isInstanceOf(UnsupportedOperationException.class);

    }

    @Test
    void bigDecimalAddReturnsNewObject() {
        BigDecimal price = new BigDecimal("10");
        BigDecimal newPrice = price.add(new BigDecimal("20"));
        assertThat(price).isEqualByComparingTo("10");
        assertThat(newPrice).isEqualByComparingTo("30");

    }
}
