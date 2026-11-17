A building has several floors and several elevators. People call an elevator from a floor and then choose a destination inside it.

Requirements

1. The building is set up with a fixed number of floors and elevators. Every elevator starts idle at the ground floor.
2. A person on a floor can request to go up or down. The system assigns one elevator to that request.
3. The assigned elevator is the nearest one that is idle or already moving toward that floor in the same direction.
4. A person inside an elevator can select any valid destination floor.
5. An elevator serves all stops in its current direction before reversing.
6. Time advances one step at a time: each step moves every active elevator by one floor, and it stops where it has a pending stop.
7. At any time, you can see each elevator’s floor, direction and pending stops.

Test at least: nearest-elevator selection, picking up a second passenger on the way, reversing direction, and an invalid floor.