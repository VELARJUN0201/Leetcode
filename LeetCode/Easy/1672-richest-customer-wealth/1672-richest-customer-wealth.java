class Solution {
    public int maximumWealth(int[][] a) {
        int w = 0;
        for(int i = 0;i<a.length;i++){
            int temp = 0;
            for(int j = 0;j<a[0].length;j++){
                temp += a[i][j];
            }
            w=Math.max(w,temp);
        }
        return w;
    }
}