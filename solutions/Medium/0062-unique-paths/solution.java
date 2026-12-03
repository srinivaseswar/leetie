// ──────────────────────────────────────────────────
// Problem  : 62. Unique Paths
// Difficulty: Medium
// Tags     : Math, Dynamic Programming, Combinatorics
// Link     : https://leetcode.com/problems/unique-paths/
// Runtime  : 1 ms (beats 28%)
// Memory   : 41788000 (beats 47%)
// Language : java
// Copyright: (c) 2026 srinivaseswar. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int uniquePaths(int m, int n) {
        int[] []grid = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i == 0 || j== 0){
                    grid[i][j] = 1;                
            }else {
                grid[i][j] = grid[i-1][j] + grid[i][j-1];
            }
} }   
return grid[m-1][n-1];    
    }
}