// Problem: First Matching Character From Both Ends
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/first-matching-character-from-both-ends/
// Solved on: 2026-12-14T14:30:37.619Z


class Solution {
    public int firstMatchingIndex(String s) {

        int n = s.length();

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}

