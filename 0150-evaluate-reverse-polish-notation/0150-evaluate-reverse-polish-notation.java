class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        int n = tokens.length;
        int ans= 0;
        for(int i=0;i<n;i++){
            String s = tokens[i];
            if(s.equals("+") || s.equals("-") ||s.equals("*") ||s.equals("/")){
                int a1 = st.pop();
                int a2 =  st.pop();
                if(s.equals("+")){
                    ans = a1+a2;
                    st.push(ans);
                }else if(s.equals("-")){
                    ans = (a2-a1);
                    st.push(ans);
                }else if(s.equals("*")){
                    ans = a1*a2;
                    st.push(ans);
                }else if(s.equals("/")){
                    ans = a2/a1;
                    st.push(ans);
                }
            }else {
                int a = Integer.parseInt(s);
                st.push(a);
            }
        }
        return st.pop();
    }
}