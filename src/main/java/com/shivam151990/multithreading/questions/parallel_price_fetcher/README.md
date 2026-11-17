Parallel Price Fetcher

A shopping page shows the price of one product from several sellers. Fetching one seller’s price is slow.

Requirements:

1. You are given a list of sellers. Fetching a seller’s price takes a simulated 1 second.
2. Fetch all prices at the same time using a pool of 4 workers.
3. Return the prices in the same order as the input list of sellers.
4. With 8 sellers, the whole fetch takes about 2 seconds, not 8.
5. If one seller’s fetch fails, that seller’s price is reported as “unavailable” and the others are still returned.