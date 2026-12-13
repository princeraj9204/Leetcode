class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ll = new ArrayList<>();
        generate(n,0,0,ll,"");
        return ll;
    }
    public static void generate(int n,int open,int close,List<String> ll,String ans){
        if(open == n && close  == n){
            ll.add(ans);
        }
        if(open > n || close > open){
            return;
        }
        generate(n,open+1,close,ll,ans+"(");
        generate(n,open,close+1,ll,ans+")");
    }
}