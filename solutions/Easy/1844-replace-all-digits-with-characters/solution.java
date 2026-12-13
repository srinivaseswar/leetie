// ──────────────────────────────────────────────────
// Problem  : 1844. Replace All Digits with Characters
// Difficulty: Easy
// Tags     : String
// Link     : https://leetcode.com/problems/replace-all-digits-with-characters/
// Runtime  : 0 ms (beats 100%)
// Memory   : 42544000 (beats 35%)
// Language : java
// Copyright: (c) 2026 srinivaseswar. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        for (int i = 1; i < chars.length; i += 2) {
            chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
        }
        return new String(chars);
    }
}