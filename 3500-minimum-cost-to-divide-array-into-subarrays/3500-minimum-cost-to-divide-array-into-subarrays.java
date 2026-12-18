class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] preNum = new long[n + 1];
        long[] preCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            preNum[i + 1] = preNum[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            long kShift = (long) k * (preCost[n] - preCost[i]);

            for (int j = i; j < n; j++) {
                long curr = preNum[j + 1] * (preCost[j + 1] - preCost[i]) + kShift + dp[j + 1];
                best = Math.min(best, curr);
            }
            dp[i] = best;
        }

        return dp[0];
    }
}