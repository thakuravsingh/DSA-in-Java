class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int i = 0;
        int j = n - 1;
        int ans = -1;
        while(i <= j){
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(j);
            if(ch1 == ch2){
                ans = i;
                break;
            }
            i++;
            j--;
        }
        return ans;
    }
}