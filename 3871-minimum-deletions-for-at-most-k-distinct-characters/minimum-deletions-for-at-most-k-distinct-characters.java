class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray()) freq[ch-'a']++;
        int count = 0;
        for(int i = 0; i < 26; i++) {
            if(freq[i] == 0) freq[i] = Integer.MAX_VALUE;
            else count++;
        }
        Arrays.sort(freq);
        int ans = 0;
        for(int i = 0; i < 26; i++){
            if(count <= k) return ans;
            ans += freq[i];
            count--;
        }
        return ans;
    }
}