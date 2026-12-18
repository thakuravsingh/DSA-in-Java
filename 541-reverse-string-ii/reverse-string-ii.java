class Solution {
    public String reverseStr(String s, int k) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        int cur = 0;
        for(int i = 0; i < n; i+=(2*k)){
            StringBuilder sub = new StringBuilder();
            sub.append(s.substring(i,Math.min(i+k,n)));
            sub.reverse();
            sb.append(sub);
            if(i + k < n) sb.append(s.substring(i+k,Math.min(i+2*k,n)));
        }
        return sb.toString();
    }
}