// Problem: House Robber
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/house-robber/
// Solved on: 2026-12-03T05:34:26.159Z


class Solution {
    public int rob(int[] nums) {
        int prev2 = 0;
        int prev1 = 0;
        for (int i = 0; i < nums.length; i++) {
            int current = Math.max(
                prev1,
                nums[i] + prev2
            );
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}
