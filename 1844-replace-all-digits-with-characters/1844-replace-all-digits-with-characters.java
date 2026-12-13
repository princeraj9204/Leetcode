class Solution {
    public String replaceDigits(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int a = ch-'0';
                char b = st.peek();
                int k = b+a;
                if(a > 122){
                    int f = a-122;
                    int g = f+65-1;
                    char chh = (char)(g);
                    st.push(chh);
                }else {
                    char chh = (char)(k);
                    st.push(chh);
                }
            }else {
                st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}