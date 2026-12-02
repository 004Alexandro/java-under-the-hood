package io.github.alexandro.block01;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TeamTest {
    List<String> members = new ArrayList<>();
    Team team;

    @BeforeEach
    void init() {
        members.add("Alex");
        members.add("John");
        team = new Team("Team name", members);
    }

    @Test
    void sourceListChangesDoNotAffectTeam() {
        members.add("Bill");

        assertThat(team.getMembers()).containsExactly("Alex", "John");
    }

    @Test
    void membersCannotBeModifiedFromOutside() {
        assertThatThrownBy(() -> team.getMembers().add("Bill")).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void nullMembersAreRejected() {
        members.add(null);

        assertThatThrownBy(() -> new Team("Team name 2", members)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> new Team("Team name 3", null)).isInstanceOf(NullPointerException.class);
    }
}
