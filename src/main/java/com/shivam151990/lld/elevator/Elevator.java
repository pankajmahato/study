package com.shivam151990.lld.elevator;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class Elevator {
    @Getter
    private final int id;
    @Getter
    private int floor;
    @Getter
    private Direction direction;

    // Destinations chosen inside the cabin
    private final TreeSet<Integer> cabinStops = new TreeSet<>();
    // Hall calls, kept per direction so an elevator going up does not stop for someone who wants to go down
    private final TreeSet<Integer> upCalls = new TreeSet<>();
    private final TreeSet<Integer> downCalls = new TreeSet<>();

    public Elevator(int id) {
        this.id = id;
        this.floor = 0;
        this.direction = Direction.IDLE;
    }

    public boolean isIdle() {
        return direction == Direction.IDLE;
    }

    public void addHallCall(int target, Direction requested) {
        if (isIdle() && target == floor) {
            return; // already here, doors open immediately
        }
        (requested == Direction.UP ? upCalls : downCalls).add(target);
        startIfIdle();
    }

    public void addCabinStop(int target) {
        if (target == floor) {
            return;
        }
        cabinStops.add(target);
        startIfIdle();
    }

    // An elevator with somewhere to go is no longer idle, so it can't be picked as an idle elevator again
    private void startIfIdle() {
        if (isIdle()) {
            direction = chooseDirection();
        }
    }

    /** Moves one floor and stops if there is a pending stop at the new floor. */
    public void step() {
        if (!hasStops()) {
            direction = Direction.IDLE;
            return;
        }
        if (isIdle() || !hasStopsAhead(direction)) {
            direction = chooseDirection();
        }

        floor += direction == Direction.UP ? 1 : -1;

        boolean lastStopAhead = !hasStopsAhead(direction);
        if (shouldStop(lastStopAhead)) {
            cabinStops.remove(floor);
            callsFor(direction).remove(floor);
            if (lastStopAhead) {
                // turning around here also serves anyone waiting to go the other way
                callsFor(opposite(direction)).remove(floor);
            }
        }

        if (!hasStops()) {
            direction = Direction.IDLE;
        } else if (!hasStopsAhead(direction)) {
            direction = opposite(direction);
        }
    }

    public ElevatorStatus getStatus() {
        TreeSet<Integer> all = new TreeSet<>(cabinStops);
        all.addAll(upCalls);
        all.addAll(downCalls);
        return new ElevatorStatus(id, floor, direction, new ArrayList<>(all));
    }

    private boolean shouldStop(boolean lastStopAhead) {
        if (cabinStops.contains(floor) || callsFor(direction).contains(floor)) {
            return true;
        }
        return lastStopAhead && callsFor(opposite(direction)).contains(floor);
    }

    private Direction chooseDirection() {
        Integer nearest = null;
        for (int stop : allStops()) {
            if (stop == floor) {
                continue; // served when the elevator comes back the other way
            }
            if (nearest == null || Math.abs(stop - floor) < Math.abs(nearest - floor)) {
                nearest = stop;
            }
        }
        return nearest > floor ? Direction.UP : Direction.DOWN;
    }

    private boolean hasStopsAhead(Direction dir) {
        for (int stop : allStops()) {
            if (dir == Direction.UP && stop > floor || dir == Direction.DOWN && stop < floor) {
                return true;
            }
        }
        return false;
    }

    private boolean hasStops() {
        return !cabinStops.isEmpty() || !upCalls.isEmpty() || !downCalls.isEmpty();
    }

    private List<Integer> allStops() {
        List<Integer> all = new ArrayList<>(cabinStops);
        all.addAll(upCalls);
        all.addAll(downCalls);
        return all;
    }

    private TreeSet<Integer> callsFor(Direction dir) {
        return dir == Direction.UP ? upCalls : downCalls;
    }

    private static Direction opposite(Direction dir) {
        return dir == Direction.UP ? Direction.DOWN : Direction.UP;
    }
}
