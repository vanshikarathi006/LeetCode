class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        // Count upright pyramids
        int total = countUpright(grid, m, n);
        
        // Reverse rows vertically to count inverse pyramids using the same logic
        int[][] reversedGrid = new int[m][n];
        for (int r = 0; r < m; r++) {
            reversedGrid[r] = grid[m - 1 - r];
        }
        
        total += countUpright(reversedGrid, m, n);
        return total;
    }
    
    private int countUpright(int[][] grid, int m, int n) {
        int[][] dp = new int[m][n];
        int count = 0;
        
        // Base case: bottom row
        for (int c = 0; c < n; c++) {
            dp[m - 1][c] = grid[m - 1][c];
        }
        
        // Fill DP table from bottom to top
        for (int r = m - 2; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (c > 0 && c < n - 1 && grid[r + 1][c] == 1) {
                        dp[r][c] = 1 + Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1]);
                    } else {
                        dp[r][c] = 1;
                    }
                    // Add number of pyramids of height >= 2 with apex (r, c)
                    count += dp[r][c] - 1;
                }
            }
        }
        
        return count;
    }
}