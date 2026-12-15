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
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        ArrayList<int[]> arr = new ArrayList<>();
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(land[i][j] == 1){
                    arr.add(bfs(land,i,j));
                }
            }
        }
        int[][] ans = new int[arr.size()][4];
        for(int i = 0; i < arr.size(); i++){
            int[] a = arr.get(i);
            ans[i][0] = a[0];
            ans[i][1] = a[1];
            ans[i][2] = a[2];
            ans[i][3] = a[3];
        }
        return ans;
    }
    public int[] bfs(int[][] land, int row, int col){
        int m = land.length;
        int n = land[0].length;
        int[] ans = new int[4];
        ans[0] = row;
        ans[1] = col;
        Queue<Pair> q = new ArrayDeque<>();
        land[row][col] = 0;
        q.add(new Pair(row,col));
        int er = -1;
        int ec = -1;
        while(!q.isEmpty()){
            Pair front = q.remove();
            er = Math.max(er,front.row);
            ec = Math.max(ec,front.col);
            for(int i = 0; i < 4; i++){
                int newR = front.row + dir[i][0];
                int newC = front.col + dir[i][1];
                if(newR >= 0 && newR < m && newC >= 0 && newC < n){
                    if(land[newR][newC] == 1){
                        q.add(new Pair(newR,newC));
                        land[newR][newC] = 0;
                    }
                }
            }
        }
        ans[2] = er;
        ans[3] = ec;
        return ans;
    }
}