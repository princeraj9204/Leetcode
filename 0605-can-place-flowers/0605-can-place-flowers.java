class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int len = flowerbed.length;
        if(len == 1 && flowerbed[0] == 0 && n == 1){
            return true;
        }
        if(len > 1 && n > 0 && flowerbed[0] == 0 && flowerbed[1] == 0){
            flowerbed[0] = 1;
            n--;
        }
        if(len > 2 && n > 0 && flowerbed[len-1] == 0 && flowerbed[len-2] == 0){
            flowerbed[len-1] = 1;
            n--;
        }
        if(n == 0){
            return true;
        }
        for(int i=1;i<flowerbed.length-1;i++){
            int a = flowerbed[i-1];
            int b = flowerbed[i];
            int c = flowerbed[i+1];
            if(a == 0 && c == 0 && b != 1){
                flowerbed[i] = 1;
                n--;
            }
            if(n == 0){
                return true;
            }
        }
        return false;
    }
}