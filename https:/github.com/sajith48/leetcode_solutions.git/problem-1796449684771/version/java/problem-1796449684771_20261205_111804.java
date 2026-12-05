// Last updated: 12/5/2026, 11:18:04 AM
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n = nums.length;
4        k %= n;
5        ArrayList<Integer> a = new ArrayList<>();
6        for(int i = n-k;i<n;i++)a.add(nums[i]);
7        for(int i = 0;i<n-k;i++)a.add(nums[i]);
8        for(int i=0;i<n;i++)nums[i] = a.get(i);
9    }
10}