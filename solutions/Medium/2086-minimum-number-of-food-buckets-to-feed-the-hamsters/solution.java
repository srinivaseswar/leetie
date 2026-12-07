// ──────────────────────────────────────────────────
// Problem  : 2086. Minimum Number of Food Buckets to Feed the Hamsters
// Difficulty: Medium
// Tags     : String, Dynamic Programming, Greedy
// Link     : https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
// Runtime  : 4 ms (beats 100%)
// Memory   : 45932000 (beats 87%)
// Language : java
// Copyright: (c) 2026 srinivaseswar. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;
        int i = 0;

        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    // Place bucket to the right; it can also feed hamsters[i + 2]
                    buckets++;
                    i += 3;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    // Right isn't open, so place bucket to the left
                    buckets++;
                    i += 1;
                } else {
                    // No adjacent empty slot available
                    return -1;
                }
            } else {
                i++;
            }
        }

        return buckets;
    }
}