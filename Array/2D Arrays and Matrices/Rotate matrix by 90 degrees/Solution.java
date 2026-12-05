class Solution {
    public void rotateMatrix(int[][] mat) {
        // code here
        int m = mat.length;
        int n = mat[0].length;
        
        for(int i = 0; i < m; i++){
            int j = 0;
            int k = n - 1;
            
            while(j < k){
                int temp = mat[i][j];
                mat[i][j] = mat[i][k];
                mat[i][k] = temp;
                j++;
                k--;
            }
        }
        
        for(int i = 0; i < m; i++){
            for(int j = 0; j < i; j++){
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }
    }
}