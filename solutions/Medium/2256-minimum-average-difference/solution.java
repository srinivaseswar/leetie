// ──────────────────────────────────────────────────
// Problem  : 2256. Minimum Average Difference
// Difficulty: Medium
// Tags     : Array, Prefix Sum
// Link     : https://leetcode.com/problems/minimum-average-difference/
// Runtime  : 5 ms (beats 92%)
// Memory   : 92280000 (beats 68%)
// Language : java
// Copyright: (c) 2026 srinivaseswar. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int bestIndex = -1;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long leftAvg = leftSum / (i + 1);

            long rightAvg = 0;
            int rightCount = n - i - 1;
            if (rightCount > 0) {
                long rightSum = totalSum - leftSum;
                rightAvg = rightSum / rightCount;
            }

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                bestIndex = i;
            }
        }

        return bestIndex;
    }
}