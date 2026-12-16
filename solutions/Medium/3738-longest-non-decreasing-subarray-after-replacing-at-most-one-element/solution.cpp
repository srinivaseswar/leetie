// ──────────────────────────────────────────────────
// Problem  : 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element
// Difficulty: Medium
// Tags     : Array, Dynamic Programming
// Link     : https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/
// Runtime  : 33 ms (beats 51%)
// Memory   : 190208000 (beats 13%)
// Language : cpp
// Copyright: (c) 2026 srinivaseswar. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
public:
    int longestSubarray(vector<int>& nums) {
        int n = static_cast<int>(nums.size());
        if (n <= 2) {
            return n;
        }

        vector<int> pref(n, 1);
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                pref[i] = pref[i - 1] + 1;
            }
            ans = max(ans, pref[i]);
        }

        vector<int> suff(n, 1);
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            }
            ans = max(ans, suff[i]);
        }

        ans = max(ans, 1 + suff[1]);
        ans = max(ans, 1 + pref[n - 2]);

        for (int i = 1; i < n - 1; i++) {
            ans = max(ans, pref[i - 1] + 1);
            ans = max(ans, suff[i + 1] + 1);
            if (nums[i - 1] <= nums[i + 1]) {
                ans = max(ans, pref[i - 1] + 1 + suff[i + 1]);
            }
        }

        return ans;
    }
};