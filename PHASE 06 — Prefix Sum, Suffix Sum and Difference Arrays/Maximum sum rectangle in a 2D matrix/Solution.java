import java.util.Arrays;

class Solution {
    public int maxRectSum(int mat[][]) {
        // code here
        int R = mat.length;
        int C = mat[0].length;
        int maxSum = Integer.MIN_VALUE;
        int[] temp = new int[R]; 

        for (int left = 0; left < C; left++) {
            Arrays.fill(temp, 0);

            for (int right = left; right < C; right++) {

                for (int row = 0; row < R; row++) {
                    temp[row] += mat[row][right];
                }

                int currentMax = kadane(temp);
                maxSum = Math.max(maxSum, currentMax);
            }
        }

        return maxSum;
    }
    private int kadane(int[] arr) {
        int maxSoFar = arr[0];
        int currSum = arr[0];
    
        for (int i = 1; i < arr.length; i++) {
            currSum = Math.max(arr[i], currSum + arr[i]);
            maxSoFar = Math.max(maxSoFar, currSum);
        }
    
        return maxSoFar;
    }
}