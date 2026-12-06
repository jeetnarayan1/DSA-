
import java.util.ArrayList;

class Solution {
    public static ArrayList<Integer> diagView(int mat[][]) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        
        int m = mat.length;
        for(int d = 0; d < 2 * m - 1; d++){
            int startRow = Math.max(0,d-m+1);
            int endRow = Math.min(d,m-1);
            
            for(int row = startRow; row <= endRow; row++){
                int col = d - row;
                ans.add(mat[row][col]);
                col--;
            }
        }
        return ans;
        
    }
}
