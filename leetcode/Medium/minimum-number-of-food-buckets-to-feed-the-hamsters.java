// Problem: Minimum Number of Food Buckets to Feed the Hamsters
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
// Solved on: 2026-12-07T13:52:03.791Z


class Solution {
    public int minimumBuckets(String hamsters) {

        char[] arr = hamsters.toCharArray();

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 'H') {

                // Check whether left already has a bucket
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Try placing bucket on the right
                if (i + 1 < arr.length && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                }

                // Otherwise try placing bucket on the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                }

                // No possible position
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}
