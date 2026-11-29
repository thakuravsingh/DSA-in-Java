class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            for(int j = 0; j < n; j++){
                if(i != j && isConnected[i][j] == 1) adj.get(i).add(j);
            }
        }
        boolean[] visited = new boolean[n];
        int count = 0;
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                bfs(adj,visited,i);
                count++;
            }
        }
        return count;
    }
    public void bfs(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int src){
        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        visited[src] = true;
        while(!q.isEmpty()){
            int front = q.remove();
            for(int ele : adj.get(front)){
                if(!visited[ele]){
                    q.add(ele);
                    visited[ele] = true;
                }
            }
        }
    }
}