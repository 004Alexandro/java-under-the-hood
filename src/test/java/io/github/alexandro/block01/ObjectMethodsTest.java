package io.github.alexandro.block01;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

import org.junit.jupiter.api.Test;

class ObjectMethodsTest {

    //without overriding hashCode method
    static class SalonId {
        private final long value;

        SalonId(long value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            SalonId salonId = (SalonId) o;
            return value == salonId.value;
        }

    }

    //overloading method equals, not overriding
    static class ServiceCode {
        private final String code;

        ServiceCode(String code) {
            this.code = code;
        }

        public boolean equals(ServiceCode o) {
            if (o == null || getClass() != o.getClass()) return false;
            return Objects.equals(code, o.code);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(code);
        }
    }

    static class MutableSlot {
        private LocalTime start;

        public MutableSlot(LocalTime start) {
            this.start = start;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            MutableSlot that = (MutableSlot) o;
            return Objects.equals(start, that.start);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(start);
        }
    }

    @Test
    void defaultToStringIsClassNameAtHexHashCode() {
        Object object = new Object();
        assertThat(object.toString()).isEqualTo("java.lang.Object" + "@" + Integer.toHexString(object.hashCode()));
    }

    @Test
    void equalsWithoutHashCodeWorksInListButNotInHashSet() {
        List<SalonId> list = List.of(new SalonId(123));
        Set<SalonId> set = new HashSet<>(List.of(new SalonId(123)));

        assertThat(list.contains(new SalonId(123))).isTrue();
        assertThat(set.contains(new SalonId(123))).isFalse();

    }

    @Test
    void overloadedEqualsIsIgnoredByCollections() {
        List<ServiceCode> list = List.of(new ServiceCode("123"));
        Set<ServiceCode> set = new HashSet<>(List.of(new ServiceCode("123")));

        assertThat(new ServiceCode("123").equals(new ServiceCode("123"))).isTrue();
        assertThat(list.contains(new ServiceCode("123"))).isFalse();
        assertThat(set.contains(new ServiceCode("123"))).isFalse();

    }

    @Test
    void mutatedKeyIsLostInHashSet() {
        MutableSlot mutableSlot = new MutableSlot(LocalTime.of(12, 0));
        Set<MutableSlot> set = new HashSet<>();
        set.add(mutableSlot);
        mutableSlot.start = LocalTime.of(13, 0);

        assertThat(set.contains(mutableSlot)).isFalse();
        assertThat(set.remove(mutableSlot)).isFalse();
        assertThat(set.size()).isEqualTo(1);
    }

    @Test
    void bigDecimalEqualsComparesScaleButCompareToDoesNot() {
        BigDecimal bigDecimal1 = new BigDecimal("2.0");
        BigDecimal bigDecimal2 = new BigDecimal("2.00");
        Set<BigDecimal> set = new HashSet<>(List.of(bigDecimal1, bigDecimal2));
        Set<BigDecimal> treeSet = new TreeSet<>(List.of(bigDecimal1, bigDecimal2));

        assertThat(bigDecimal1.equals(bigDecimal2)).isFalse();
        assertThat(bigDecimal1.compareTo(bigDecimal2)).isZero();
        assertThat(set.size()).isEqualTo(2);
        assertThat(treeSet.size()).isEqualTo(1);

    }

}
