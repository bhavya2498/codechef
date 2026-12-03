// Problem: Candy
// Platform: leetcode
// Rating/Difficulty: Hard
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/candy/
// Solved on: 2026-12-03T04:26:46.335Z

class Solution {
    public int candy(int[] ratings) {
        int[] candies=new int[ratings.length];
        for(int i=0;i<candies.length;i++){
            candies[i]=1;
        }
        for(int i=1;i<candies.length;i++){
            if(ratings[i]>ratings[i-1]){
                candies[i]=candies[i-1]+1;
            }
        }
        for(int i=candies.length-2;i>=0;i--){
            if(ratings[i]>ratings[i+1]){
                if(candies[i]<=candies[i+1])
                candies[i]=candies[i+1]+1;
            }

        }
        int count=0;
        for(int i:candies){
            count+=i;
        }
        return count;
        
    }
}