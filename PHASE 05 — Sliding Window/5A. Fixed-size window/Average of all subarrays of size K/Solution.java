class Solution{
    public double[] findAverages(int[] arr, int k) {
        int n = arr.length;
        if (n < k || k <= 0) return new double[0];

        double[] result = new double[n - k + 1];
        double windowSum = 0;

        // 1. Compute the sum of the first window
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        result[0] = windowSum / k;

        // 2. Slide the window across the rest of the array
        for (int i = k; i < n; i++) {
            windowSum += arr[i] - arr[i - k];
            result[i - k + 1] = windowSum / k;
        }

        return result;
    }
}