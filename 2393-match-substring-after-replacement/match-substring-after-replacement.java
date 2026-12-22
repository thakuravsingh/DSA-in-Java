class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,HashSet<Character>> map = new HashMap<>();
        for(char[] arr : mappings){
            if(!map.containsKey(arr[0])) map.put(arr[0],new HashSet<>());
            map.get(arr[0]).add(arr[1]);
        }
        int m = s.length();
        int n = sub.length();
        for(int i = 0; i <= m - n; i++){
            if(s.charAt(i) == sub.charAt(0) || (map.containsKey(sub.charAt(0)) && map.get(sub.charAt(0)).contains(s.charAt(i)))){
                boolean flag = true;
                int idx = 1;
                for(int j = i + 1; j < i + n; j++,idx++){
                    if(s.charAt(j) == sub.charAt(idx) || (map.containsKey(sub.charAt(idx)) && map.get(sub.charAt(idx)).contains(s.charAt(j)))) continue;
                    else{
                        flag = false;
                        break;
                    }
                }
                if(flag) return true;
            }
        }
        return false;
    }
}