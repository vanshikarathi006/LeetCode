class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark ranges covered by existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Sweep left-to-right and greedily install bulbs
        int coverage = 0;
        int coveredUntil = -1;
        int added = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];
            if (coverage == 0 && i > coveredUntil) {
                added++;
                coveredUntil = i + 2; // Installing at i + 1 covers [i, i + 2]
            }
        }

        return added;
    }
}