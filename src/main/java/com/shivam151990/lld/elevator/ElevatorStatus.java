package com.shivam151990.lld.elevator;

import java.util.List;

public record ElevatorStatus(int id, int floor, Direction direction, List<Integer> pendingStops) {
}
