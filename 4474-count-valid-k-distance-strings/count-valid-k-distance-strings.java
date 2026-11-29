class Solution {
    int mod = (int)1e9+7;
    public int countValidStrings(int n, int k) {
        long pro = 1;
        for(int i = 0; i < n; i++){
            if(i < k) pro = (26 * pro) % mod;
            else pro = (25 * pro) % mod;
        }
        return (int)pro;
    }
}