class Solution {
    int[] parent;
    int[] size;
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        size = new int[n];
        for(int i = 0; i < n; i++){
            parent[i] = i;
            size[i] = 1;
        }
        for(List<Integer> pair : pairs){
            int u = pair.getFirst();
            int v = pair.getLast();
            union(u,v);
        }
        HashMap<Integer,ArrayList<Integer>> map = new HashMap<>();
        for(int i = 0; i < n; i++){
            int leader = find(i);
            if(!map.containsKey(leader)) map.put(leader,new ArrayList<>());
            map.get(leader).add(i);
        }
        char[] res = s.toCharArray();
        for(List<Integer> indices : map.values()) {
            char[] chars = new char[indices.size()];
            for (int k = 0; k < indices.size(); k++) chars[k] = s.charAt(indices.get(k));
            Arrays.sort(chars);
            for (int k = 0; k < indices.size(); k++) res[indices.get(k)] = chars[k];
        }
        return new String(res);
    }
    public void union(int u, int v){
        int leaderU = find(u);
        int leaderV = find(v);
        if(leaderU != leaderV){
            if(size[leaderU] >= size[leaderV]){
                parent[leaderV] = leaderU;
                size[leaderU] += size[leaderV];
            }
            else{
                parent[leaderU] = leaderV;
                size[leaderV] += size[leaderU];
            }
        }
    }
    public int find(int node){
        if(parent[node] == node) return node;
        return parent[node] = find(parent[node]);
    }
}