class Solution {
    public void rotateMatrix(int[][] arr) {
        
        int m = arr.length, n = arr[0].length;
        int numOfTime;
        if(m % 2 == 0) numOfTime = m/2 - 1;
        else numOfTime = m/2;
        for(int i = 0; i <= numOfTime; i++){
            int limit = n;
            if(m % 2 == 1 && i == numOfTime) limit = limit/2;
            for(int j = 0; j < limit; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[m-1-i][n-1-j];
                arr[m-1-i][n-1-j] = temp;
            }
        }
    }
}