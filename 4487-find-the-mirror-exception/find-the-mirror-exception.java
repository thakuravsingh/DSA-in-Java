class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int ele : nums) set.add(ele);
        for(int ele : nums){
            int num = ele;
            int rev = 0;
            while(num != 0){
                int rem = num % 10;
                rev = rev * 10 + rem;
                num /= 10;
            }
            if(!set.contains(rev)) return ele;
        }
        return -1;
    }
}