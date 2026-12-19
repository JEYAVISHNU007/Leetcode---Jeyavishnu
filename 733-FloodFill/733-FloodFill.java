// Last updated: 19/12/2026, 21:40:02
class Solution {
    public void dfs(int[][] grid,int sr,int sc,int color,int oldColor){
        int n=grid.length;
        int m=grid[0].length;
        if(sr<0||sc<0||sr>=n||sc>=m||grid[sr][sc]!=oldColor||grid[sr][sc]==color){
            return;
        }
        grid[sr][sc]=color;
        dfs(grid,sr+1,sc,color,oldColor);
        dfs(grid,sr-1,sc,color,oldColor);
        dfs(grid,sr,sc+1,color,oldColor);
        dfs(grid,sr,sc-1,color,oldColor);
    }
    public int[][] floodFill(int[][] grid, int sr, int sc, int color) {
        int oldColor=grid[sr][sc];
        dfs(grid,sr,sc,color,oldColor);
        return grid;
        

    }
}