package io.github.alexandro.block01;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

class AutoboxingTest {


    @Test
    void integerCacheReturnsSameInstanceOnlyUpTo127() {
        assertThat(Integer.valueOf(127)).isSameAs(Integer.valueOf(127));
        assertThat(Integer.valueOf(128)).isNotSameAs(Integer.valueOf(128));
        assertThat(Integer.valueOf(128)).isEqualTo(Integer.valueOf(128));

    }

    @Test
    void unboxingNullThrowsNullPointerException() {
        Map<String, Integer> map = new HashMap<>();
        assertThatThrownBy(() -> {
            int result = map.get("1");
        }).isInstanceOf(NullPointerException.class);
    }

    @Test
    void listRemoveWithIntRemovesByIndex() {
        List<Integer> list = new ArrayList<>(List.of(1, 50, 100));
        list.remove(1);
        list.remove(Integer.valueOf(100));

        assertThat(list).containsOnly(1);

    }
}
