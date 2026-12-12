class Solution {
    public int areaOfMaxDiagonal(int[][] dimensions) {
        int max=0,area=0;

        for (int[] arr:dimensions) {
            int l=arr[0],w=arr[1];
            int d=l*l+w*w;

            if (d>max||(d==max&&l*w>area)) {
                max=d;
                area=l*w;
            }
        }
        return area;
    }
}