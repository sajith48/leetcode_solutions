// Last updated: 12/6/2026, 9:26:37 AM
1class Solution {
2    public int[] simulateArray(int[] nums, int k) {
3        for(int i=0;i<k;i++){
4            int[] updated = nums.clone();
5            for(int j=0;j<nums.length;j++){
6                if(j>0 && nums[j] > nums[j-1])updated[j]++;
7                if(j<nums.length-1 && nums[j] <= nums[j+1])updated[j]--;
8            }
9            nums = updated;
10        }
11        return nums;
12    }
13}