package io.github.alexandro.block02;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.junit.jupiter.api.Test;

class CountingSetTest {

    static class InheritedCountingSet<E> extends HashSet<E> {
        int added = 0;

        @Override
        public boolean add(E e) {
            added++;
            return super.add(e);
        }

        @Override
        public boolean addAll(Collection<? extends E> c) {
            added += c.size();
            return super.addAll(c);
        }
    }

    @Test
    void inheritedCounterCountsAddAllTwice() {
        InheritedCountingSet<String> set = new InheritedCountingSet<>();
        set.addAll(Set.of("Alex", "Alice", "Bob"));

        assertThat(set.added).isEqualTo(6);
        assertThat(set.equals(Set.of("Alex", "Alice", "Bob"))).isTrue();
    }

    @Test
    void countsEachElementOfAddAllOnce() {

        CountingSet<String> set = new CountingSet<>(new HashSet<>());
        set.addAll(Set.of("Alex", "Alice", "Bob"));

        assertThat(set.addAttempts()).isEqualTo(3);
        assertThat(set).containsExactlyInAnyOrder("Alex", "Alice", "Bob");

    }

    @Test
    void worksWithAnyWrappedSet() {
        CountingSet<String> tree = new CountingSet<>(new TreeSet<>());
        tree.add("b");
        tree.addAll(List.of("a", "c"));

        assertThat(tree.addAttempts()).isEqualTo(3);
        assertThat(tree).containsExactly("a", "b", "c");
    }

}
