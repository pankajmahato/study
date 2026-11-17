package com.shivam151990.lld.elevator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ElevatorService {

    // Floors are numbered 0 (ground) to floors - 1
    private final int floors;
    private final List<Elevator> elevators = new ArrayList<>();

    public ElevatorService(int floors, int elevatorCount) {
        if (floors < 2 || elevatorCount < 1) {
            throw new IllegalArgumentException("Need at least 2 floors and 1 elevator");
        }
        this.floors = floors;
        for (int i = 0; i < elevatorCount; i++) {
            elevators.add(new Elevator(i));
        }
    }

    /** Hall call from a floor. Returns the id of the assigned elevator. */
    public int requestElevator(int floor, Direction direction) {
        validateFloor(floor);
        if (direction == Direction.IDLE
                || direction == Direction.UP && floor == floors - 1
                || direction == Direction.DOWN && floor == 0) {
            throw new IllegalArgumentException("Cannot go " + direction + " from floor " + floor);
        }
        Elevator elevator = chooseElevator(floor, direction);
        elevator.addHallCall(floor, direction);
        return elevator.getId();
    }

    /** Destination chosen by a passenger inside the given elevator. */
    public void selectDestination(int elevatorId, int floor) {
        validateFloor(floor);
        if (elevatorId < 0 || elevatorId >= elevators.size()) {
            throw new IllegalArgumentException("Invalid elevator: " + elevatorId);
        }
        elevators.get(elevatorId).addCabinStop(floor);
    }

    public void step() {
        elevators.forEach(Elevator::step);
    }

    public List<ElevatorStatus> getStatus() {
        return elevators.stream().map(Elevator::getStatus).toList();
    }

    private Elevator chooseElevator(int floor, Direction direction) {
        Comparator<Elevator> byDistance = Comparator.comparingInt(e -> Math.abs(e.getFloor() - floor));
        Optional<Elevator> best = elevators.stream()
                .filter(e -> e.isIdle() || isMovingToward(e, floor, direction))
                .min(byDistance);
        // Nobody idle or on the way: fall back to the nearest elevator, it will get there after its current run
        return best.orElseGet(() -> elevators.stream().min(byDistance).orElseThrow());
    }

    private boolean isMovingToward(Elevator e, int floor, Direction direction) {
        if (e.getDirection() != direction) {
            return false;
        }
        return direction == Direction.UP ? e.getFloor() < floor : e.getFloor() > floor;
    }

    private void validateFloor(int floor) {
        if (floor < 0 || floor >= floors) {
            throw new IllegalArgumentException("Invalid floor: " + floor);
        }
    }
}
