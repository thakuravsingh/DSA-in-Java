class Solution {
    static int[][] dir = {{0,1},{1,0},{0,-1},{-1,0}};
    static class Pair{
        int row;
        int col;
        Pair(int row, int col){
            this.row = row;
            this.col = col;
        }
    }
    public int shortestBridge(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] vis = new boolean[m][n];
        for(int i = 0; i < m; i++){
            boolean isFirstFound = false;
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1){
                    bfs(grid,vis,i,j);
                    isFirstFound = true;
                    break;
                }
            }
            if(isFirstFound) break;
        }
        int[][] dist = new int[m][n];
        Queue<Pair> q = new LinkedList<>();
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(vis[i][j]) {
                    q.add(new Pair(i, j));
                }
            }
        }
        while(!q.isEmpty()){
            Pair front = q.remove();
            for(int i = 0; i < 4; i++){
                int newR = front.row + dir[i][0];
                int newC = front.col + dir[i][1];
                if(newR >= 0 && newR < m && newC >= 0 && newC < n){
                    if(!vis[newR][newC]){
                        vis[newR][newC] = true;
                        dist[newR][newC] = dist[front.row][front.col] + 1;
                        q.add(new Pair(newR,newC));
                    }
                }
            }
        }
        int ans = Integer.MAX_VALUE;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1 && dist[i][j] != 0) ans = Math.min(ans,dist[i][j]);
            }
        }
        return ans - 1;
    }
    public static void bfs(int[][] grid, boolean[][] vis, int row, int col){
        int m = grid.length;
        int n = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(row,col));
        vis[row][col] = true;
        while(!q.isEmpty()){
            Pair front = q.remove();
            for(int i = 0; i < 4; i++){
                int newR = front.row + dir[i][0];
                int newC = front.col + dir[i][1];
                if(newR >= 0 && newR < m && newC >= 0 && newC < n){
                    if(!vis[newR][newC] && grid[newR][newC] == 1){
                        vis[newR][newC] = true;
                        q.add(new Pair(newR,newC));
                    }
                }
            }
        }
    }
}