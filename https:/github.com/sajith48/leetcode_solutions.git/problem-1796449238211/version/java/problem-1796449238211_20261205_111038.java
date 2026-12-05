// Last updated: 12/5/2026, 11:10:38 AM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int n = nums.length;
4        if (n <= 2) {
5            return n;
6        }
7        
8        int k = 2;
9        for (int i = 2; i < n; i++) {
10            if (nums[i] != nums[k - 2]) {
11                if (k != i) {
12                    nums[k] = nums[i];
13                }
14                k++;
15            }
16        }
17        
18        return k;
19    }
20}
21