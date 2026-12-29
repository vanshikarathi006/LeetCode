class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        if (edges.length == 0) {
            Arrays.sort(score);
            int total = 0;
            for (int i = 0; i < n; i++) {
                total += (i + 1) * score[i];
            }
            return total;
        }

        // prereq[v] has bit u set if there is a directed edge u -> v
        int[] prereq = new int[n];
        for (int[] e : edges) {
            prereq[e[1]] |= (1 << e[0]);
        }

        int full = (1 << n) - 1;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            int cur = dp[mask];
            if (cur == -1) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;
            int remaining = full ^ mask;

            while (remaining != 0) {
                int bit = remaining & -remaining;
                int node = Integer.numberOfTrailingZeros(bit);
                remaining ^= bit;

                // Check if all prerequisites of `node` are already processed
                if ((prereq[node] & mask) == prereq[node]) {
                    int nextMask = mask | bit;
                    int val = cur + pos * score[node];
                    if (val > dp[nextMask]) {
                        dp[nextMask] = val;
                    }
                }
            }
        }

        return dp[full];
    }
}