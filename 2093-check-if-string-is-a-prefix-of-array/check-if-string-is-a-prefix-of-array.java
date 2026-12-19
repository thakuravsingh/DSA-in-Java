class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans = "";
        for(String str : words){
            ans += str;
            if(ans.length() > s.length()) return false;
            if(s.equals(ans)) return true;
        }
        return false;
    }
}