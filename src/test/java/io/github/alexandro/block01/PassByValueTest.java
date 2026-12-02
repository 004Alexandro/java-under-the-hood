package io.github.alexandro.block01;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class PassByValueTest {

    @Test
    void methodCanMutateObjectThroughCopiedReference() {
        List<String> stringList = new ArrayList<>();
        addString(stringList);

        assertThat(stringList).containsExactly("New String");
    }

    @Test
    void methodCannotReassignCallersVariable() {
        List<String> stringList = new ArrayList<>(List.of("original"));
        replaceWithNewList(stringList);

        assertThat(stringList).containsExactly("original");
    }

    private static void addString(List<String> strings) {
        strings.add("New String");
    }

    private static void replaceWithNewList(List<String> members) {
        members = new ArrayList<>(List.of("replacement"));
    }
}
