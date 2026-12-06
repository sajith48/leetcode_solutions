// Last updated: 12/6/2026, 10:59:50 PM
1class Solution {
2    int n,m;
3    public int numIslands(char[][] grid) {
4        if(grid==null || grid.length==0)return 0;
5        n = grid.length;
6        m = grid[0].length;
7        int count=0;
8        for(int i=0;i<n;i++){
9            for(int j=0;j<m;j++){
10                if(grid[i][j]=='1'){
11                    count++;
12                    dfs(grid,i,j);
13            }
14        }
15    }
16    return count;
17    }
18    public void dfs(char[][] grid,int i,int j){
19        if(i<0 || j<0 || i>=n || j>=m || grid[i][j]=='0')return;
20        grid[i][j]='0';
21        dfs(grid,i-1,j);
22        dfs(grid,i+1,j);
23        dfs(grid,i,j-1);
24        dfs(grid,i,j+1);
25
26    }
27}