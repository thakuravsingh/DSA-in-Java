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
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;
        boolean[][] visited = new boolean[m][n];
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(sr,sc));
        int colour = image[sr][sc];
        image[sr][sc] = color;
        visited[sr][sc] = true;
        while(!q.isEmpty()){
            Pair front = q.remove();
            for(int i = 0; i < 4; i++){
                int newR = front.row + dir[i][0];
                int newC = front.col + dir[i][1];
                if(newR >= 0 && newR < image.length && newC >= 0 && newC < image[0].length){
                    if(image[newR][newC] == colour && !visited[newR][newC]){
                        image[newR][newC] = color;
                        visited[newR][newC] = true;
                        q.add(new Pair(newR,newC));
                    }
                }
            }
        }
        return image;
    }
}