class Solution {
    public int rowWithMax1s(int[][] arr) {
        // code here
        int m = arr.length,n = arr[0].length;
        int maxRow = -1;
        int j = n - 1;
        int i = 0;
        while(j >= 0 && i < m){
            if(arr[i][j] == 0){
                i++;
            }
            
            else {
                maxRow = i;
                j--;
            }
        }
        return maxRow;
    }
}