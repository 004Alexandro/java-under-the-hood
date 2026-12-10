package io.github.alexandro.block02;

import java.time.Duration;
import java.time.LocalTime;

public record TimeSlot(LocalTime start, Duration length) { }
