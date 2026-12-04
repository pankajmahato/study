package com.shivam151990;

import com.shivam151990.lld.elevator.Direction;
import com.shivam151990.lld.elevator.ElevatorService;
import com.shivam151990.lld.elevator.ElevatorStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ElevatorTest {

    private ElevatorService service;

    @BeforeEach
    public void before() {
        service = new ElevatorService(10, 2);
    }

    private void steps(int n) {
        for (int i = 0; i < n; i++) {
            service.step();
        }
    }

    private ElevatorStatus status(int id) {
        return service.getStatus().get(id);
    }

    // ---- 1. initial state ----

    @Test
    public void elevatorsStartIdleAtGroundFloor() {
        for (ElevatorStatus s : service.getStatus()) {
            assertEquals(0, s.floor());
            assertEquals(Direction.IDLE, s.direction());
            assertTrue(s.pendingStops().isEmpty());
        }
    }

    // ---- 2/3. nearest-elevator selection ----

    @Test
    public void nearestIdleElevatorIsAssigned() {
        // move elevator 0 to floor 6
        service.selectDestination(0, 6);
        steps(6);
        assertEquals(6, status(0).floor());
        assertEquals(Direction.IDLE, status(0).direction());

        assertEquals(0, service.requestElevator(5, Direction.DOWN));
        assertEquals(1, service.requestElevator(1, Direction.UP));
    }

    @Test
    public void elevatorMovingAwayIsNotAssigned() {
        // elevator 0 heads up to 8, elevator 1 stays idle at 0
        service.selectDestination(0, 8);
        steps(3);
        assertEquals(3, status(0).floor());

        // floor 2 is behind elevator 0, so idle elevator 1 is chosen
        assertEquals(1, service.requestElevator(2, Direction.UP));
        // floor 5 is ahead of elevator 0 in the same direction, and it is nearer than elevator 1
        assertEquals(0, service.requestElevator(5, Direction.UP));
    }

    @Test
    public void elevatorMovingInOppositeDirectionIsNotAssigned() {
        service.selectDestination(0, 8);
        steps(3);
        // elevator 0 is going up past floor 5, but this passenger wants to go down
        assertEquals(1, service.requestElevator(5, Direction.DOWN));
    }

    // ---- 4/6. second passenger on the way ----

    @Test
    public void picksUpSecondPassengerOnTheWay() {
        service = new ElevatorService(10, 1);
        service.requestElevator(0, Direction.UP); // already there
        service.selectDestination(0, 8);
        steps(2);

        assertEquals(0, service.requestElevator(4, Direction.UP));
        assertEquals(List.of(4, 8), status(0).pendingStops());

        steps(2);
        assertEquals(4, status(0).floor());
        assertEquals(List.of(8), status(0).pendingStops());
        assertEquals(Direction.UP, status(0).direction());

        service.selectDestination(0, 6);
        steps(2);
        assertEquals(6, status(0).floor());
        assertEquals(List.of(8), status(0).pendingStops());

        steps(2);
        assertEquals(8, status(0).floor());
        assertEquals(Direction.IDLE, status(0).direction());
        assertTrue(status(0).pendingStops().isEmpty());
    }

    // ---- 5. reversing direction ----

    @Test
    public void servesAllStopsUpBeforeReversing() {
        service = new ElevatorService(10, 1);
        service.selectDestination(0, 5);
        steps(3);
        // floor 1 is behind, floor 7 is ahead: 7 must be served first
        service.selectDestination(0, 1);
        service.selectDestination(0, 7);

        steps(2);
        assertEquals(5, status(0).floor());
        assertEquals(Direction.UP, status(0).direction());

        steps(2);
        assertEquals(7, status(0).floor());
        assertEquals(Direction.DOWN, status(0).direction());
        assertEquals(List.of(1), status(0).pendingStops());

        steps(6);
        assertEquals(1, status(0).floor());
        assertEquals(Direction.IDLE, status(0).direction());
    }

    @Test
    public void downCallIsServedOnTheWayBack() {
        service = new ElevatorService(10, 1);
        service.selectDestination(0, 8);
        steps(1);
        // fallback assignment: the only elevator takes it even though it is going up
        service.requestElevator(4, Direction.DOWN);

        steps(3);
        assertEquals(4, status(0).floor());
        // doesn't stop for a down call while going up
        assertEquals(List.of(4, 8), status(0).pendingStops());

        steps(4);
        assertEquals(8, status(0).floor());
        assertEquals(Direction.DOWN, status(0).direction());

        steps(4);
        assertEquals(4, status(0).floor());
        assertEquals(Direction.IDLE, status(0).direction());
        assertTrue(status(0).pendingStops().isEmpty());
    }

    @Test
    public void turnsAroundAtTopmostDownCall() {
        service = new ElevatorService(10, 1);
        service.requestElevator(6, Direction.DOWN);
        steps(6);
        assertEquals(6, status(0).floor());
        assertTrue(status(0).pendingStops().isEmpty());
        assertEquals(Direction.IDLE, status(0).direction());
    }

    // ---- invalid input ----

    @Test
    public void invalidFloorRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.requestElevator(10, Direction.DOWN));
        assertThrows(IllegalArgumentException.class, () -> service.requestElevator(-1, Direction.UP));
        assertThrows(IllegalArgumentException.class, () -> service.selectDestination(0, 42));
        assertThrows(IllegalArgumentException.class, () -> service.selectDestination(5, 3));
    }

    @Test
    public void impossibleDirectionRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.requestElevator(9, Direction.UP));
        assertThrows(IllegalArgumentException.class, () -> service.requestElevator(0, Direction.DOWN));
        assertThrows(IllegalArgumentException.class, () -> service.requestElevator(3, Direction.IDLE));
    }
}
