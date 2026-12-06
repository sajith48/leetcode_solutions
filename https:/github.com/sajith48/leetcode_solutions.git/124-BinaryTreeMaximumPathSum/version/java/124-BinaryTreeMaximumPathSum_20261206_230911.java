// Last updated: 12/6/2026, 11:09:11 PM
1/**
2 * Definition for a binary tree node.
3 * public class TreeNode {
4 *     int val;
5 *     TreeNode left;
6 *     TreeNode right;
7 *     TreeNode() {}
8 *     TreeNode(int val) { this.val = val; }
9 *     TreeNode(int val, TreeNode left, TreeNode right) {
10 *         this.val = val;
11 *         this.left = left;
12 *         this.right = right;
13 *     }
14 * }
15 */
16class Solution {
17    private int globalMaxSum;
18
19    public int maxPathSum(TreeNode root) {
20        // Initialize with the smallest possible integer value
21        globalMaxSum = Integer.MIN_VALUE;
22        calculateMaxGain(root);
23        return globalMaxSum;
24    }
25
26    private int calculateMaxGain(TreeNode node) {
27        if (node == null) {
28            return 0;
29        }
30
31
32        int leftGain = Math.max(calculateMaxGain(node.left), 0);
33        int rightGain = Math.max(calculateMaxGain(node.right), 0);
34
35        int currentPathSum = node.val + leftGain + rightGain;
36
37        globalMaxSum = Math.max(globalMaxSum, currentPathSum);
38
39        return node.val + Math.max(leftGain, rightGain);
40    }
41}