
class Solution {
    public int minimumBuckets(String hamsters) {

        int n = hamsters.length();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = (hamsters.charAt(i) == 'H') ? 1 : 0;
        }
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 1) {
                if ((i > 0 && arr[i-1] == 2) ||
                    (i < n-1 && arr[i+1] == 2)) {
                    continue;
                }
                if (i < n-1 && arr[i+1] == 0) {
                    arr[i+1] = 2;
                    count++;
                }
                else if (i > 0 && arr[i-1] == 0) {
                    arr[i-1] = 2;
                    count++;
                }
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}
