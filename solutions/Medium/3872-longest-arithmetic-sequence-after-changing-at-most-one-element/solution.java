// ──────────────────────────────────────────────────
// Problem  : 3872. Longest Arithmetic Sequence After Changing At Most One Element
// Difficulty: Medium
// Tags     : Array, Enumeration
// Link     : https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
// Runtime  : 30 ms (beats 56%)
// Memory   : 162064000 (beats 62%)
// Language : java
// Copyright: (c) 2026 srinivaseswar. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = 2;
            if (i >= 2 &&
                nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;
            if (i + 2 < n &&
                nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = Math.min(n, 2);

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);

            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            if (i > 0 && i < n - 1) {
                long sum = (long) nums[i - 1] + nums[i + 1];

                if (sum % 2 == 0) {
                    long diff = sum / 2 - nums[i - 1];
                    int len = 3;

                    if (i >= 2 &&
                        nums[i - 1] - nums[i - 2] == diff) {
                        len += left[i - 1] - 1;
                    }

                    if (i + 2 < n &&
                        nums[i + 2] - nums[i + 1] == diff) {
                        len += right[i + 1] - 1;
                    }

                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}