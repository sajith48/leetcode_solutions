// Last updated: 12/5/2026, 9:20:55 PM
1class Solution {
2    public String decryptMessage(String s) {
3        String tolv = s;
4        String[] tokens = tolv.split(" ");
5        StringBuilder result = new StringBuilder();
6        for(int i=0;i<tokens.length;i++){
7            String token = tokens[i];
8            int hashi = token.indexOf('#');
9            String word = token.substring(0,hashi);
10            int key = Integer.parseInt(token.substring(hashi+1))%26;
11            for(int j=0;j<word.length();j++){
12                char ch = word.charAt(j);
13                int shift = (ch - 'a' - key+26)%26;
14                result.append((char)('a' + shift));
15            }
16            if(i<tokens.length-1)result.append(" ");
17        }
18        return result.toString();
19    }
20}