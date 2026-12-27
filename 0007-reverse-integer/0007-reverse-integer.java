class Solution {
    public int reverse(int x) {
        int rev = 0;
        int max = Integer.MAX_VALUE;
        int min = Integer.MIN_VALUE;
        while(x != 0){
            int a = x %10;
            if(rev > max/10 || rev == max && a > 7){
                return 0;
            }
            if(rev < min/10 || rev == min && a < -8){
                return 0;
            }
            rev = rev*10+a;
            x /= 10;
        }
        return rev;
    }
}