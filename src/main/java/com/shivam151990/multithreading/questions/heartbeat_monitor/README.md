A service pings its dependencies on a schedule and raises an alert when one stops responding.

Requirements

1. Ping each of 3 dependencies every 2 seconds, starting immediately.
2. A ping takes a simulated 500 ms. One dependency’s ping occasionally takes 3 seconds.
3. A dependency that fails 3 pings in a row is marked down, and an alert is printed once.
4. A dependency that is down gets pinged every 10 seconds instead, until it succeeds again.
5. Monitoring of one dependency can be stopped without affecting the others.
6. A ping that throws an error must not stop future pings for that dependency.

Check: run for 30 seconds with one dependency that always fails.