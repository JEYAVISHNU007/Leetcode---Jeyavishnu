// Last updated: 19/12/2026, 21:39:00
class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        if(grid[0][0]==1 || grid[n-1][m-1]==1)   // FIX 1
            return -1;

        Queue<int[]> q = new LinkedList<>();
        boolean[][] visit=new boolean[n][m];
        q.add(new int[]{0,0});
        visit[0][0] = true;                      // FIX 2
        int level=1;                             // FIX 5
       
        while(!q.isEmpty()){
            int size = q.size();
            for(int s = 0; s < size; s++) {
                int[] cell = q.poll();           // FIX 4
                int i = cell[0];
                int j = cell[1];
               
                if(i==n-1 && j==m-1)             // FIX 3
                    return level;

                int[][] child = {{i+1,j},{i-1,j},{i,j+1},{i,j-1},
                                 {i+1,j+1},{i-1,j-1},{i-1,j+1},{i+1,j-1}};
                for(int k = 0;k<8;k++){ // 8 directions
                    int ci = child[k][0];
                    int cj = child[k][1];
                    if(ci >= 0 && ci<n && cj>=0 && cj < m && grid[ci][cj] == 0 && !visit[ci][cj]){
                        visit[ci][cj] = true;
                        q.add(new int[]{ci,cj});
                    }
                }
            }
            level++;
        }
        return -1;
    }
}


