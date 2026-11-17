First Answer Wins

A translation feature asks three providers for the same translation and uses whichever answers first.

Requirements:

1. Send the same text to all three providers at once. Each takes a random 1 to 3 seconds.
2. Use the first successful answer and stop waiting for the others.
3. A provider that fails is ignored as long as another one succeeds.
4. If all three fail, report a failure.
5. If no provider answers within 2 seconds, report a timeout.

Check: print which provider won, and confirm the slower tasks were interrupted.