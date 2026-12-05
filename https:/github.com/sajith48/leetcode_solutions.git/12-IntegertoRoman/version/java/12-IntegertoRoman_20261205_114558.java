// Last updated: 12/5/2026, 11:45:58 AM
1class Solution {
2    public String intToRoman(int num) {
3
4        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
5        String[] symbols = {
6            "M", "CM", "D", "CD", "C", "XC",
7            "L", "XL", "X", "IX", "V", "IV", "I"
8        };
9
10        StringBuilder sb = new StringBuilder();
11
12        for (int i = 0; i < values.length; i++) {
13            while (num >= values[i]) {
14                num -= values[i];
15                sb.append(symbols[i]);
16            }
17        }
18
19        return sb.toString();
20    }
21}
22