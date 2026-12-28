class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] visible = new int[n+1];
        for(int i = 0; i < n; i++){
            if(lights[i] > 0){
                int l = Math.max(0,i-lights[i]);
                int r = Math.min(n-1,i+lights[i]);
                visible[l]++;
                visible[r+1]--;
            }
        }
        for(int i = 1; i <= n; i++) visible[i] += visible[i-1];
        for(int i = 0; i < n; i++) if(visible[i] > 0) lights[i] = 1;
        int ans = 0;
        for(int i = 0; i < n;){
            while(i < n && lights[i] != 0) i++;
            int j = i;
            while(j < n && lights[j] == 0) j++;
            ans += ((j-i) / 3);
            if((j-i) % 3 != 0) ans++;
            i = j;
        }
        return ans;
    }
}