class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder res = new StringBuilder();
        for(int i = 0; i < n; i++){
            char cur = s.charAt(i);
            if(i % 2 == 0) res.append(cur);
            else{
                char prev = s.charAt(i-1);
                res.append((char)(prev + (cur-'0')));
            }

        }
        return res.toString();
    }
}