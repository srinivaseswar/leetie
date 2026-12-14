// ──────────────────────────────────────────────────
// Problem  : 2088. Count Fertile Pyramids in a Land
// Difficulty: Hard
// Tags     : Array, Dynamic Programming, Matrix
// Link     : https://leetcode.com/problems/count-fertile-pyramids-in-a-land/
// Runtime  : 13 ms (beats 61%)
// Memory   : 68988000 (beats 29%)
// Language : java
// Copyright: (c) 2026 srinivaseswar. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Regular pyramids: apex at top (r, c), expanding downward
        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r + 1 < m && grid[r + 1][c] == 1) {
                        int left = (c - 1 >= 0) ? dp[r + 1][c - 1] : 0;
                        int right = (c + 1 < n) ? dp[r + 1][c + 1] : 0;
                        dp[r][c] = 1 + Math.min(left, right);
                    } else {
                        dp[r][c] = 1;
                    }
                    total += dp[r][c] - 1;
                }
            }
        }

        // 2. Inverse pyramids: apex at bottom (r, c), expanding upward
        int[][] inv = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r - 1 >= 0 && grid[r - 1][c] == 1) {
                        int left = (c - 1 >= 0) ? inv[r - 1][c - 1] : 0;
                        int right = (c + 1 < n) ? inv[r - 1][c + 1] : 0;
                        inv[r][c] = 1 + Math.min(left, right);
                    } else {
                        inv[r][c] = 1;
                    }
                    total += inv[r][c] - 1;
                }
            }
        }

        return total;
    }
}