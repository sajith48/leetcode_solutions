// Last updated: 12/5/2026, 10:53:03 AM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3      Set<Integer> seen = new HashSet<>();
4      int writeIndex = 0;
5
6        for (int num : nums) {
7            if (seen.add(num)) {
8                nums[writeIndex++] = num; 
9            }
10        }
11      return writeIndex;
12    }
13}