class Solution {
    class Pair implements Comparable<Pair>{
        int node;
        long delay;
        Pair(int node, long delay){
            this.node = node;
            this.delay = delay;
        }
        public int compareTo(Pair temp){
            return Long.compare(this.delay,temp.delay);
        }
    }
    public long[] earliestActivationTimes(int n, int[][] edges, int[] requiredSignals) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(new Pair(v,edge[2]));
        }
        long[] dist = new long[n];
        Arrays.fill(dist,-1);
        dist[0] = 0;
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(0,0));
        for(Pair ele : adj.get(0)) pq.add(new Pair(ele.node,ele.delay));
        while(!pq.isEmpty()){
            Pair top = pq.remove();
            requiredSignals[top.node]--;
            if(top.node == 0 || requiredSignals[top.node] != 0) continue;
            dist[top.node] = top.delay;
            for(Pair ele : adj.get(top.node)){
                pq.add(new Pair(ele.node,ele.delay+top.delay));
            }
        }
        return dist;
    }
}