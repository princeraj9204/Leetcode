class Solution {
    public int lengthOfLongestSubstring(String s) {
        int fre[] = new int[256];
        int si=0,ei=0,maxlength=0;
        while(ei < s.length()){
            char c = s.charAt(ei);
            fre[c]++;
            while(fre[c] > 1){
                char ch = s.charAt(si);
                fre[ch]--;
                si++;
            }
            maxlength = Math.max(maxlength,ei-si+1);
            ei++;
        }
        return maxlength;
    }
}