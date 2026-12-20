class Solution {
    public int maxScore(int[] cardPoints, int k) {
        // code here.
        int lSum = 0, rSum = 0, maxSum = 0;
        for(int i = 0; i < k; i++){
            lSum += cardPoints[i];
            maxSum = lSum;
        }
        int rIndx = cardPoints.length - 1;
        for(int i = k - 1; i >=0; i--){
            lSum -= cardPoints[i];
            rSum += cardPoints[rIndx];
            rIndx--;
            maxSum = Math.max(maxSum,lSum+rSum);
        }
        return maxSum;
    }
}
