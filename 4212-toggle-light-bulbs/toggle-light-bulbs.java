class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int ele : bulbs){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        List<Integer> ans = new ArrayList<>();
        for(int key : map.keySet()){
            int val = map.get(key);
            if(val % 2 != 0) ans.add(key);
        }
        Collections.sort(ans);
        return ans;
    }
}