class Solution {
    private static final int OFFSET = 1000;
    private Boolean[][][] memo;
    private String s1, s2;
    private int n1, n2;
    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        this.memo = new Boolean[n1 + 1][n2 + 1][2000];
        return dfs(0, 0, 0);
    }
    private boolean dfs(int i, int j, int diff) {
        // Both strings are fully consumed; valid iff no unmatched wildcards remain
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        if (memo[i][j][diff + OFFSET] != null) {
            return memo[i][j][diff + OFFSET];
        }

        boolean res = false;

        // Case 1: Both are aligned (diff == 0) and point to letters
        if (diff == 0 && i < n1 && j < n2
                && !Character.isDigit(s1.charAt(i))
                && !Character.isDigit(s2.charAt(j))) {
            if (s1.charAt(i) == s2.charAt(j)) {
                res = dfs(i + 1, j + 1, 0);
            }
        }
        // Case 2: s1 needs to catch up (diff <= 0)
        else if (diff <= 0 && i < n1) {
            if (Character.isDigit(s1.charAt(i))) {
                int val = 0;
                for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                    val = val * 10 + (s1.charAt(k) - '0');
                    if (dfs(k + 1, j, diff + val)) {
                        res = true;
                        break;
                    }
                }
            } else if (diff < 0) {
                // Consume a letter in s1 against a pending wildcard from s2
                res = dfs(i + 1, j, diff + 1);
            }
        }

        // Case 3: s2 needs to catch up (diff >= 0)
        // Note: Checked independently when diff == 0 and s1[i] is a letter while s2[j] is a digit
        if (!res && diff >= 0 && j < n2) {
            if (Character.isDigit(s2.charAt(j))) {
                int val = 0;
                for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                    val = val * 10 + (s2.charAt(k) - '0');
                    if (dfs(i, k + 1, diff - val)) {
                        res = true;
                        break;
                    }
                }
            } else if (diff > 0) {
                // Consume a letter in s2 against a pending wildcard from s1
                res = dfs(i, j + 1, diff - 1);
            }
        }

        return memo[i][j][diff + OFFSET] = res;
    }
}