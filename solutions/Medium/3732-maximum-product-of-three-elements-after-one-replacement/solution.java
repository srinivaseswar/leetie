// ──────────────────────────────────────────────────
// Problem  : 3732. Maximum Product of Three Elements After One Replacement
// Difficulty: Medium
// Tags     : Array, Math, Greedy, Sorting
// Link     : https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
// Runtime  : 3 ms (beats 100%)
// Memory   : 96280000 (beats 94%)
// Language : java
// Copyright: (c) 2026 srinivaseswar. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE, max3 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;

        for (int num : nums) {
            long val = num;

            if (val >= max1) {
                max3 = max2;
                max2 = max1;
                max1 = val;
            } else if (val >= max2) {
                max3 = max2;
                max2 = val;
            } else if (val > max3) {
                max3 = val;
            }

            if (val <= min1) {
                min2 = min1;
                min1 = val;
            } else if (val < min2) {
                min2 = val;
            }
        }

        final long BOUND = 100_000L;

        // Best pair magnitude * 10^5 (handles both +10^5 and -10^5 cases cleanly)
        long bestPairAbs = Math.max(
            Math.max(Math.abs(max1 * max2), Math.abs(min1 * min2)),
            Math.abs(min1 * max1)
        );
        long ans = BOUND * bestPairAbs;

        // Also consider existing 3-element products in case replacement doesn't beat them
        long noReplacementBest = Math.max(max1 * max2 * max3, min1 * min2 * max1);
        return Math.max(ans, noReplacementBest);
    }
}