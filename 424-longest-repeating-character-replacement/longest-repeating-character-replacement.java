class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int max = 0;
        for(int idx = 'A'; idx <= 'Z'; idx++){
            int count = k;
            HashSet<Integer> set = new HashSet<>();
            int i,j;
            for(i = 0, j = 0; j < n; j++){
                if(s.charAt(j) != idx){
                    count--;
                    set.add(j);
                }
                while(i < n && count < 0){
                    if(set.contains(i)){
                        set.remove(i);
                        count++;
                    }
                    i++;
                }
                max = Math.max(max,j-i+1);
            }
        }
        return max;
    }
}