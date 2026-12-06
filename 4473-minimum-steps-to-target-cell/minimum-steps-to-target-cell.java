class Solution {
    int[][] dir = {{-1,0},{0,1},{1,0},{0,-1}};
    int[] bits = {1,2,4,8};
    class Pair {
        int row;
        int col;
        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        int[][] dist = new int[m][n];
        for(int i = 0; i < m; i++) {
            if(dist[i][0] == 0 && (grid[i][0] & bits[3]) != 0) {
                q.add(new Pair(i, 0));
                dist[i][0] = 1;
            }
            if(dist[i][n-1] == 0&& (grid[i][n - 1] & bits[1]) != 0) {
                q.add(new Pair(i, n - 1));
                dist[i][n-1] = 1;
            }
        }
        for(int j = 0; j < n; j++) {
            if(dist[0][j] == 0&& (grid[0][j] & bits[0]) != 0) {
                q.add(new Pair(0, j));
                dist[0][j] = 1;
            }
            if(dist[m-1][j] == 0 && (grid[m - 1][j] & bits[2]) != 0) {
                q.add(new Pair(m - 1, j));
                dist[m-1][j] = 1;
            }
        }
        while(!q.isEmpty()){
            Pair front  = q.remove();
            if(front.row == target[0] && front.col == target[1]) break;
            for(int i = 0; i < 4; i++){
                int newR = front.row + dir[i][0];
                int newC = front.col + dir[i][1];
                if(newR >= 0 && newR < m && newC >= 0 && newC < n){
                    if(dist[newR][newC] == 0 && (bits[i] & grid[front.row][front.col]) != 0){
                        dist[newR][newC] = dist[front.row][front.col] + 1;
                        q.add(new Pair(newR,newC));
                    }
                }
            }
        }
        if(dist[target[0]][target[1]] == 0) dist[target[0]][target[1]] = -1;
        return dist[target[0]][target[1]];
    }
}