class Solution {
    public String decryptMessage(String s) {
        int n = s.length();
        ArrayList<Integer> keys = new ArrayList<>();
        for(int i = 0; i < n;){
            if((s.charAt(i) >= 'a' && s.charAt(i) <= 'z') || (s.charAt(i) == '#') || (s.charAt(i) == ' ')) {
                i++;
                continue;
            }
            int j = i;
            StringBuilder num = new StringBuilder();
            while(j < n){
                char ch = s.charAt(j);
                if((ch >= 'a' && ch <= 'z') || (ch == '#') || (ch == ' ')) break;
                num.append(ch);
                j++;
            }
            int key = Integer.parseInt(num.toString()) % 26;
            keys.add(key);
            i = j;
        }
        StringBuilder sb = new StringBuilder();
        int idx = 0;
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(ch == '#') idx++;
            else if(ch >= 'a' && ch <= 'z'){
                int ascii = s.charAt(i) - keys.get(idx);
                if(ascii < 97) ascii += 26;
                sb.append((char)ascii);
                
            }
            else if(ch == ' ') sb.append(' ');
            else continue;
        }
        return sb.toString();
    }
}