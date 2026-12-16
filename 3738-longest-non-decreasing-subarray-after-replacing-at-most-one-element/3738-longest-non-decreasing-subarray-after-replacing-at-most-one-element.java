class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n; // Any array of length 1 or 2 can be made non-decreasing in at most 1 move
        }

        int[] pref = new int[n];
        int[] suff = new int[n];

        pref[0] = 1;
        int maxLen = 1;
        for (int i = 1; i < n; i++) {
            pref[i] = (nums[i] >= nums[i - 1]) ? pref[i - 1] + 1 : 1;
            maxLen = Math.max(maxLen, pref[i]);
        }

        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = (nums[i] <= nums[i + 1]) ? suff[i + 1] + 1 : 1;
        }

        // Check replacing boundary elements
        maxLen = Math.max(maxLen, 1 + suff[1]);         // Replace index 0
        maxLen = Math.max(maxLen, pref[n - 2] + 1);     // Replace index n - 1

        // Check replacing each interior element i
        for (int i = 1; i < n - 1; i++) {
            // Extend either the left segment or right segment independently
            maxLen = Math.max(maxLen, pref[i - 1] + 1);
            maxLen = Math.max(maxLen, suff[i + 1] + 1);

            // Bridge left and right segments if their boundary values allow it
            if (nums[i - 1] <= nums[i + 1]) {
                maxLen = Math.max(maxLen, pref[i - 1] + 1 + suff[i + 1]);
            }
        }

        return maxLen;
    }
}