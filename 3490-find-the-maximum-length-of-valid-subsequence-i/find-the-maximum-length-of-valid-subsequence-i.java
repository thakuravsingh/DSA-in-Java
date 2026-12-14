class Solution {
    public int maximumLength(int[] nums) {
        int n = nums.length;

        // same parity

        int even = 0;
        int odd = 0;
        for(int i = 0; i < n; i++){
            if(nums[i] % 2 == 0) even++;
            else odd++;
        }
        int max = Math.max(even,odd);

        // even -> odd -> even -> odd

        int alter = 1; 
        int count = 0;
        for(int i = 0; i < n; i++){
            if(alter == 0){
                if(nums[i] % 2 == 1){
                    count++;
                    alter = 1;
                }
            }
            else{
                if(nums[i] % 2 == 0){
                    count++;
                    alter = 0;
                }
            }
        }
        max = Math.max(max,count);

        // odd -> even -> odd -> even

        count = 0;
        alter = 0;
        for(int i = 0; i < n; i++){
            if(alter == 0){
                if(nums[i] % 2 == 1){
                    count++;
                    alter = 1;
                }
            }
            else{
                if(nums[i] % 2 == 0){
                    count++;
                    alter = 0;
                }
            }
        }
        return Math.max(max,count);
    }
}