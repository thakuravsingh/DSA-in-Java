class Solution {
    public String minWindow(String s, String t) {
        int m = s.length();
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ch : t.toCharArray()) map.put(ch,map.getOrDefault(ch,0)+1);
        int required = map.size();
        int formed = 0; // toavoid inner map checking
        int i = 0;
        int min = Integer.MAX_VALUE;
        String ans = "";
        for(int j = 0; j < m; j++) {
            char ch = s.charAt(j);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)-1);
                if(map.get(ch) == 0) formed++;
            }
            while(formed == required){
                if(j - i + 1 < min) {
                    min = j - i + 1;
                    ans = s.substring(i,j+1);
                }
                char left = s.charAt(i);
                if(map.containsKey(left)){
                    map.put(left, map.get(left) + 1);
                    if(map.get(left) > 0) formed--;
                }
                i++;
            }
        }
        return ans;
    }
}