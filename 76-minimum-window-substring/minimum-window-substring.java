class Solution {
    public String minWindow(String s, String t) {
        int m = s.length();
        String ans = "";
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch : t.toCharArray()) map.put(ch,map.getOrDefault(ch,0)+1);
        int i = 0;
        int min = Integer.MAX_VALUE;
        for(int j = 0; j < m; j++){
            char ch = s.charAt(j);
            if(map.containsKey(ch)) map.put(ch,map.get(ch)-1);
            while(true){
                boolean isAllCovered = true;
                for(char key : map.keySet()){
                    int freq = map.get(key);
                    if(freq > 0){
                        isAllCovered = false;
                        break;
                    }
                }
                if(isAllCovered){
                    if(j - i + 1 < min) {
                        ans = s.substring(i, j + 1);
                        min = j - i + 1;
                    }
                    if(map.containsKey(s.charAt(i))) map.put(s.charAt(i),map.get(s.charAt(i))+1);
                    if(map.containsKey(s.charAt(i)) && map.get(s.charAt(i)) > 0) {
                        i++;
                        break;
                    }
                    else i++;
                }
                else break;
            }
        }
        return ans;
    }
}