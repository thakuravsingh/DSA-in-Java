class Solution {
    public int minimumBuckets(String s) {
        int n = s.length();
        int count = 0;
        for(int i = 0; i < n;){
            char ch = s.charAt(i);
            if(ch == 'H'){
                if(i + 1 < n && s.charAt(i+1) == '.'){
                    count++;
                    i += 3;
                }
                else if(i - 1 >= 0 && s.charAt(i-1) == '.'){
                    count++;
                    i++;
                }
                else return -1;
            }
            else i++;
        }
        return count;
    }
}