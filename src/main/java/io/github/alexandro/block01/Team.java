package io.github.alexandro.block01;

import java.util.List;

public class Team {
    private final String name;
    private final List<String> members;

    public Team(String name, List<String> members) {
        this.name = name;
        this.members = List.copyOf(members);
    }

    String getName() {
        return name;
    }

    List<String> getMembers() {
        return members;
    }
}
