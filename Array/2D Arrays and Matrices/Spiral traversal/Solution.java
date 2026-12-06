
import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> spirallyTraverse(int[][] mat) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        int m = mat.length,n = mat[0].length;
        int firstRow = 0,lastRow = m - 1,firstColmn = 0,lastColmn = n-1;
        int tne = m * n;
        while(firstRow <= lastRow && firstColmn <= lastColmn){
            for(int j = firstColmn; j <= lastColmn; j++){
                ans.add(mat[firstRow][j]);
            }
            firstRow++;
            if(ans.size() == tne) break;

            for(int i = firstRow; i <= lastRow; i++){
                ans.add(mat[i][lastColmn]);
            }
            lastColmn--;
            if(ans.size() == tne) break;

            for(int j = lastColmn; j >= firstColmn; j--){
                ans.add(mat[lastRow][j]);
            }
            lastRow--;
            if(ans.size() == tne) break;

            for(int i = lastRow; i >= firstRow; i--){
                ans.add(mat[i][firstColmn]);
            }
            firstColmn++;
            if(ans.size() == tne) break;
        }
        return ans;
    }
}