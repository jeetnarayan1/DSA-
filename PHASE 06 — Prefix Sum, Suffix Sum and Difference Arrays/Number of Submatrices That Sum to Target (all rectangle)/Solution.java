import java.util.HashMap;
import java.util.Map;

class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;
        

        int[][] rowPrefix = new int[n][m];
        for (int i = 0; i < n; i++) {
            rowPrefix[i][0] = matrix[i][0];
            for (int j = 1; j < m; j++) {
                rowPrefix[i][j] = rowPrefix[i][j - 1] + matrix[i][j];
            }
        }
        
        int res = 0;
        
        for (int c1 = 0; c1 < m; c1++) {
            for (int c2 = c1; c2 < m; c2++) {
                

                Map<Integer, Integer> map = new HashMap<>();
                map.put(0, 1); 
                int currSum = 0;
                
                for (int row = 0; row < n; row++) {

                    int rowSum = rowPrefix[row][c2] - (c1 > 0 ? rowPrefix[row][c1 - 1] : 0);
                    currSum += rowSum;               
                    res += map.getOrDefault(currSum - target, 0);
                    map.put(currSum, map.getOrDefault(currSum, 0) + 1);
                }
            }
        }
        
        return res;
    }
}