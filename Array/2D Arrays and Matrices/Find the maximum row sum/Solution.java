
import java.util.ArrayList;

class MaxSum {
    public ArrayList<Integer> colMaxSum(int mat[][])
    {
 
        int idx = -1;
        int maxSum = Integer.MIN_VALUE;
        int n = mat.length;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = 0; j < n; j++) {
                sum += mat[i][j];
            }

            if (maxSum < sum) {
                maxSum = sum;
                idx = i;
            }
        }

        ArrayList<Integer> res = new ArrayList<>();
        res.add(idx);
        res.add(maxSum);

        return res;
    }
}