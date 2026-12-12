class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        int n = operations.length;
        for(int i=0;i<n;i++){
            String s = operations[i];
            if(s.equals("+")){
                int a = st.pop();
                int b = st.peek();
                st.push(a);
                st.push(a+b);
            }
            else if(s.equals("C")){
                st.pop();
            }
            else if(s.equals("D")){
                int h = st.peek();
                st.push(2*h);
            }
            else{
                int u = Integer.parseInt(s);
                st.push(u);
            }
        }
        int sum = 0;
        while(!st.isEmpty()){
            sum += st.pop();
        }
        return sum;
    }
}