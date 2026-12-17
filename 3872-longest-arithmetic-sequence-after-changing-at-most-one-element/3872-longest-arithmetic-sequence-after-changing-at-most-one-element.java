class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, right[i]);
        }

        // Extend an existing subarray by replacing an adjacent element
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
        }

        // Bridge nums[i - 1] and nums[i + 1] by replacing nums[i]
        for (int i = 1; i < n - 1; i++) {
            int diff = nums[i + 1] - nums[i - 1];
            if (diff % 2 == 0) {
                int d = diff / 2;

                int leftCount = 1;
                if (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == d) {
                    leftCount = left[i - 1];
                }

                int rightCount = 1;
                if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                    rightCount = right[i + 1];
                }

                ans = Math.max(ans, leftCount + 1 + rightCount);
            }
        }

        return ans;
    }
}