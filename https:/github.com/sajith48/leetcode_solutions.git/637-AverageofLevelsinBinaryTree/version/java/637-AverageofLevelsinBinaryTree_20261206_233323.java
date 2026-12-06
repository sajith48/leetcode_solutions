// Last updated: 12/6/2026, 11:33:23 PM
1class Solution {
2    public List<Double> averageOfLevels(TreeNode root) {
3        List<List<Integer>> levels = new ArrayList<>();
4        order(root, levels, 0);
5        
6        List<Double> result = new ArrayList<>();
7        for (List<Integer> level : levels) {
8            double sum = 0;
9            for (int val : level) {
10                sum += val;
11            }
12            result.add(sum / level.size());
13        }
14        return result;
15    }
16
17    private void order(TreeNode root, List<List<Integer>> result, int index) {
18        if (root == null) return;
19        if (result.size() == index) {
20            result.add(new ArrayList<>());
21        }
22        result.get(index).add(root.val);
23        order(root.left, result, index + 1);
24        order(root.right, result, index + 1);
25    }
26}
27