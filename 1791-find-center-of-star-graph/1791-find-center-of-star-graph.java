class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int m = edges[0].length;
        int n = edges.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                int a = edges[i][j];
                map.put(a,map.getOrDefault(a,0)+1);
            }
        }
         for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
        if(entry.getValue() == n) {
            return entry.getKey();
        }
    }
    return -1;
    }
}