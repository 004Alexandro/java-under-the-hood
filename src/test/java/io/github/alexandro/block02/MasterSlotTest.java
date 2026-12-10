package io.github.alexandro.block02;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.time.LocalTime;

import org.junit.jupiter.api.Test;

class MasterSlotTest {

    @Test
    void sameSlotAndMasterAreEqualWithSameHashCode() {
        TimeSlot first = new TimeSlot(LocalTime.of(10, 0), Duration.ofHours(1));
        TimeSlot second = new TimeSlot(LocalTime.of(10, 0), Duration.ofHours(1));

        MasterSlot alex = new MasterSlot(first, "Alex");
        MasterSlot alexSame = new MasterSlot(second, "Alex");

        assertThat(alex).isEqualTo(alexSame);
        assertThat(alex.hashCode()).isEqualTo(alexSame.hashCode());
    }

    @Test
    void differentMastersAtSameTimeAreNotEqual() {
        TimeSlot timeSlot = new TimeSlot(LocalTime.of(10, 0), Duration.ofHours(1));

        MasterSlot alex = new MasterSlot(timeSlot, "Alex");
        MasterSlot alice = new MasterSlot(timeSlot, "Alice");

        assertThat(alex).isNotEqualTo(alice);
    }

    @Test
    void comparesWithPlainTimeSlotOnlyThroughAsTimeSlot() {
        TimeSlot slot = new TimeSlot(LocalTime.of(10, 0), Duration.ofHours(1));

        MasterSlot alexMaster = new MasterSlot(slot, "Alex");

        assertThat(alexMaster.equals(slot)).isFalse();
        assertThat(slot.equals(alexMaster)).isFalse();
        assertThat(alexMaster.asTimeSlot().equals(slot)).isTrue();

    }


}
