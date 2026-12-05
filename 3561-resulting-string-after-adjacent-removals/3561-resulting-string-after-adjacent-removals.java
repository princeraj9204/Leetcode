class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!st.isEmpty()){
                char c = st.peek();
                if(Math.abs(ch-c) == 1 || (ch == 'a' && c == 'z') || (ch == 'z' && c == 'a')){
                    st.pop();
                    continue;
                }
            }
            st.push(ch);
        }
        for(char chh : st){
            sb.append(chh);
        }
        return sb.toString();
    }
}