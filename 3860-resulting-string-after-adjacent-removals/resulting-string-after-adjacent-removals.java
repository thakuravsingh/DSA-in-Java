class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(st.isEmpty()) st.push(ch);
            else{
                char peek = st.peek();
                if(Math.abs(ch-peek) == 1 || (ch == 'a' && peek == 'z') || (ch == 'z' && peek == 'a')) st.pop();
                else st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()) sb.append(st.pop());
        return sb.reverse().toString();
    }
}