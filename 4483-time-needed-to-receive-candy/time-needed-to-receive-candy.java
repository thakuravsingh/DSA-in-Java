class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int ans = -5;
        int num1 = numAdults;
        int num2 = numChildren + 1;
        while(num2 > 0){
            ans += 5;
            if(num2 - 8 >= 0) num2 -= 8;
            else{
                num1 -= (8 - num2);
                num2 = 0;
            }
            if(num1 - 4 >= 0) num1 -= 4;
            else{
                num2 -= (4 - num1);
                num1 = 0;
            }
        }
        return ans == -5 ? 0 : ans;
    }
}