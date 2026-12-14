class Solution {
    public int[] balancedSplits(String str, String[] queries) {
        int n = str.length();
        int m = queries.length;
        HashMap<String,Integer> map = new HashMap<>(); // precompute every possibility
        char l = 'a';
        char r = 'a';
        for(int i = 0; i < 351; i++){
            StringBuilder sb = new StringBuilder();
            sb.append(l);
            sb.append(r);
            String key = sb.toString();
            map.put(key,-1);
            int[] suf = new int[26];
            int sufCount = 0;
            for(int j = 0; j < n; j++){
                char ch = str.charAt(j);
                if(ch >= l && ch <= r){
                    suf[ch-'a']++;
                    if(suf[ch-'a']==1) sufCount++;
                }
            }
            if(sufCount==0) map.put(key,0);
            else{
                int[] pre = new int[26];
                int preCount = 0;
                for(int j = 0; j < n - 1; j++){
                    char ch = str.charAt(j);
                    if(ch >= l && ch <= r){
                        suf[ch-'a']--;
                        if(suf[ch-'a']==0) sufCount--;
                        pre[ch-'a']++;
                        if(pre[ch-'a']==1) preCount++;
                    }
                    if(sufCount==preCount) {
                        map.put(key, j);
                        break;
                    }
                }
            }

            if(r != 'z') r++;
            else{
                l++;
                r = l;
            }
        }
        int[] ans = new int[m];
        for(int i = 0; i < m; i++){
            ans[i] = map.get(queries[i]);
        }
        return ans;
    }
}