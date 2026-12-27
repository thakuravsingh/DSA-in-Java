class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] prefix = new int[m][n];
        for(int i = 0; i < m; i++){
            int sum = 0;
            for(int j = 0; j < n; j++){
                sum += matrix[i][j];
                prefix[i][j] = sum;
            }
        }
        int ans = 0;
        for(int sc = 0; sc < n; sc++){
            for(int j = sc; j < n; j++){
                HashMap<Integer,Integer> map = new HashMap<>();
                map.put(0,1);
                int sum = 0;
                for(int i = 0; i < m; i++){
                    sum += (sc > 0) ? prefix[i][j] - prefix[i][sc-1] : prefix[i][j];
                    if(map.containsKey(sum-target)) ans += map.get(sum-target);
                    map.put(sum,map.getOrDefault(sum,0)+1);
                }
            }
        }
        return ans;
    }
}