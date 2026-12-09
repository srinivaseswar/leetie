// ──────────────────────────────────────────────────
// Problem  : 2301. Match Substring After Replacement
// Difficulty: Hard
// Tags     : Array, Hash Table, String, String Matching
// Link     : https://leetcode.com/problems/match-substring-after-replacement/
// Runtime  : 102 ms (beats 88%)
// Memory   : 46080000 (beats 95%)
// Language : java
// Copyright: (c) 2026 srinivaseswar. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        boolean[][] canMap = new boolean[256][256];
        for (char[] pair : mappings) {
            canMap[pair[0]][pair[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char targetInS = s.charAt(i + j);
                char sourceInSub = sub.charAt(j);
                if (targetInS != sourceInSub && !canMap[sourceInSub][targetInS]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}