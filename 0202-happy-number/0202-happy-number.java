class Solution {
    public boolean isHappy(int n) {
        int arr[] = {0,1,4,9,16,25,36,49,64,81};
        HashMap<Integer,Integer> map = new HashMap<>();
        while(n > 3){
            int a = n;
            int sum = 0;
            while(a != 0){
                int b = a%10;
                sum += arr[b];
                a /= 10;
            }
            map.put(sum , map.getOrDefault(sum,0)+1);
            if(map.get(sum) > 1){
                return false;
            }
            n = sum;
        }
        if(n == 1){
            return true;
        }
        return false;
    }
}