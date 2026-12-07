// Problem: N-ary Tree Preorder Traversal
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/n-ary-tree-preorder-traversal/
// Solved on: 2026-12-07T19:14:26.656Z

class Solution {

    public List<Integer> preorder(Node root) {

        List<Integer> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        result.add(root.val);

        for (Node child : root.children) {
            result.addAll(preorder(child));
        }

        return result;
    }
}