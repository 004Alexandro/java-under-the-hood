package io.github.alexandro.block02;

import java.util.Objects;

public final class MasterSlot {
    private final TimeSlot slot;
    private final String master;

    public MasterSlot(TimeSlot slot, String master) {

        Objects.requireNonNull(slot, "Slot must not be null");
        Objects.requireNonNull(master, "Master must not be null");
        this.slot = slot;
        this.master = master;
    }

    public TimeSlot asTimeSlot() {
        return slot;
    }

    public String master() {
        return master;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || o.getClass() != getClass()) return false;
        MasterSlot other = (MasterSlot) o;
        return Objects.equals(slot, other.slot) && Objects.equals(master, other.master);
    }

    @Override
    public int hashCode() {
        return Objects.hash(slot, master);
    }

    @Override
    public String toString() {
        return slot + ", " + master;
    }


}
