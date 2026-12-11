class Solution {
    HashMap<Integer, ArrayList<Integer>> adj = new HashMap<>();
    ArrayList<Integer> path = new ArrayList<>();
    public int[][] validArrangement(int[][] pairs) {
        HashMap<Integer, Integer> inDeg = new HashMap<>();
        HashMap<Integer, Integer> outDeg = new HashMap<>();
        for(int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            if(!adj.containsKey(u)) adj.put(u,new ArrayList<>());
            if(!adj.containsKey(v)) adj.put(v,new ArrayList<>());
            adj.get(u).add(v);
            outDeg.put(u,outDeg.getOrDefault(u, 0) + 1);
            inDeg.put(v,inDeg.getOrDefault(v, 0) + 1);
        }
        int src = pairs[0][0];
        for(int node : outDeg.keySet()){
            int out = outDeg.getOrDefault(node,0);
            int in = inDeg.getOrDefault(node,0);
            if(out - in == 1) {
                src = node;
                break;
            }
        }
        dfs(src);
        Collections.reverse(path);
        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }
    public void dfs(int src) {
        ArrayList<Integer> edges = adj.get(src);
        while(!edges.isEmpty()) {
            int next = edges.remove(edges.size() - 1);
            dfs(next);
        }
        path.add(src);
    }
}