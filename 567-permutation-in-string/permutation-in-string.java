class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
        int n = s2.length();
        int[] freq = new int[26];
        for(char ch : s1.toCharArray()) freq[ch-'a']++;
        for(int i = 0, j = 0; j < n; j++){
            char ch = s2.charAt(j);
            freq[ch-'a']--;
            if(j - i + 1 == s1.length()){
                boolean flag = true;
                for(int fr : freq){
                    if(fr != 0){
                        flag = false;
                        break;
                    }
                }
                if(flag) return true;
                freq[s2.charAt(i++)-'a']++;
            }
        }
        return false;
    }
}