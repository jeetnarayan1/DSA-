class Solution {
    public boolean searchMatrix(int[][] mat, int x) {
        // code here
        int m = mat.length,n = mat[0].length;
        
        int low = 0,high = m * n - 1;
        
        while(low <= high){
            int mid = (low + high)/2;
            
            int row = mid/n;
            int col = mid % n;
            
            if(mat[row][col] == x) return true;
            else if(mat[row][col] < x) low = mid + 1;
            else high = mid - 1;
        }
        return false;
    }
}