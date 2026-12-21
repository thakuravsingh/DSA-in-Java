class Solution {
    public long subArrayRanges(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] nse = new int[n];
        for(int i = n - 1; i >= 0; i--){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) st.pop();
            if(st.isEmpty()) nse[i] = n;
            else nse[i] = st.peek();
            st.push(i);
        }
        int[] pse = new int[n];
        st.clear();
        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]) st.pop();
            if(st.isEmpty()) pse[i] = -1;
            else pse[i] = st.peek();
            st.push(i);
        }
        long sum = 0;
        for(int i = 0; i < n; i++){
            long cur = (long)(i - pse[i]) * (nse[i] - i) * arr[i];
            sum += cur;
        }
        int[] nge = new int[n];
        st.clear();
        for(int i = n - 1; i >= 0; i--){
            while(!st.isEmpty() && arr[st.peek()] <= arr[i]) st.pop();
            if(st.isEmpty()) nge[i] = n;
            else nge[i] = st.peek();
            st.push(i);
        }
        int[] pge = new int[n];
        st.clear();
        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && arr[st.peek()] < arr[i]) st.pop();
            if(st.isEmpty()) pge[i] = -1;
            else pge[i] = st.peek();
            st.push(i);
        }
        long maxSum = 0;
        for(int i = 0; i < n; i++){
            long cur = (long)(i - pge[i]) * (nge[i] - i) * arr[i];
            maxSum = (maxSum + cur);
        }
        return maxSum - sum;
    }
}