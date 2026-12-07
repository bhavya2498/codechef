// Problem: N-ary Tree Postorder Traversal
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/n-ary-tree-postorder-traversal/
// Solved on: 2026-12-07T19:16:18.549Z


class Solution {
    public List<Integer> postorder(Node root) {

        List<Integer> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        for (Node child : root.children) {
            result.addAll(postorder(child));
        }

        result.add(root.val);

        return result;
    }
}
