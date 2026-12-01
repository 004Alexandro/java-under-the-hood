package io.github.alexandro;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SetupTest {

    @Test
    void runsOnJava25() {

        int expectedVersion = 25;
        int actualVersion = Runtime.version().feature();

        assertThat(actualVersion).isEqualTo(expectedVersion);
    }
}
