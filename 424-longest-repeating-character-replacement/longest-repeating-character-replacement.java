class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int max = 0;
        for(int idx = 'A'; idx <= 'Z'; idx++){
            int count = k;
            for(int i = 0, j = 0; j < n; j++){
                if(s.charAt(j) != idx) count--;
                while(i < n && count < 0){
                    if(s.charAt(i) != idx) count++;
                    i++;
                }
                max = Math.max(max,j-i+1);
            }
        }
        return max;
    }
}