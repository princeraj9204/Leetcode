class Solution {
    public String decodeString(String s) {

        Stack<String> st1 = new Stack<>();
        Stack<Integer> st2 = new Stack<>();

        String str = "";
        int num = 0;

        for(int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if(Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }

            else if(ch == '[') {
                st2.push(num);
                st1.push(str);

                str = "";
                num = 0;
            }

            else if(ch == ']') {

                int a = st2.pop();
                String prev = st1.pop();

                String temp = str;

                for(int j = 1; j < a; j++) {
                    str += temp;
                }

                str = prev + str;
            }

            else {
                str += ch;
            }
        }

        return str;
    }
}