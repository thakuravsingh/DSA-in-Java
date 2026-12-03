class Solution {
    class Pair{
        int row;
        int col;
        Pair(int row, int col){
            this.row = row;
            this.col = col;
        }
    }
    int[][] dir = {{0,1},{0,-1},{1,0},{-1,0}};
    public int maxDistance(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        boolean isAnyWater = false;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1){
                    q.add(new Pair(i,j));
                }
                else isAnyWater = true;
            }
        }
        if(!isAnyWater) return -1;
        int time = -1;  // -1 => multisources
        while(!q.isEmpty()){
            int size = q.size();
            while(size-- > 0){
                Pair front = q.remove();
                for(int i = 0; i < 4; i++){
                    int newR = front.row + dir[i][0];
                    int newC = front.col + dir[i][1];
                    if(newR >= 0 && newR < m && newC >= 0 && newC < n){
                        if(grid[newR][newC] == 0){
                            grid[newR][newC] = 1;
                            q.add(new Pair(newR,newC));
                        }
                    }
                }
            }
            time++;
        }
        return time;
    }
}