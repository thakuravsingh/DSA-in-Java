class Solution {
    HashMap<Integer,Integer> parent;
    HashMap<Integer,Integer> size;
    public int minOperations(int[] nums) {
        int n = nums.length;
        parent = new HashMap<>();
        size = new HashMap<>();
        for(int ele : nums){
            if(!parent.containsKey(ele)) parent.put(ele,ele);
            if(!size.containsKey(ele)) size.put(ele,1);
        }
        int i = 0;
        int j = n - 1;
        int cost = 0;
        while(i < j){
            int u = nums[i];
            int v = nums[j];
            if(find(u) != find(v)){
                union(u,v);
                cost++;
            }
            i++;
            j--;
        }
        return cost;
    }
    public void union(int u, int v){
        int leaderU = find(u);
        int leaderV = find(v);
        if(leaderU != leaderV){
            if(size.get(leaderU) >= size.get(leaderV)){
                parent.put(leaderV,leaderU);
                size.put(leaderU,size.get(leaderU)+size.get(leaderV));
            }
            else{
                parent.put(leaderU,leaderV);
                size.put(leaderV,size.get(leaderU)+size.get(leaderV));
            }
        }
    }
    public int find(int node){
        if(parent.get(node) == node) return node;
        parent.put(node,find(parent.get(node)));
        return parent.get(node);
    }
}