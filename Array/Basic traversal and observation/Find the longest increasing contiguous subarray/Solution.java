class Solution {
    public ArrayList<Integer> longIncSubArr(int[] arr) {
        // code here
        int n = arr.length;

        int start = 0, bestStart = 0;
        int maxLen = 1;

        for (int i = 1; i < n; i++) {
            if (arr[i] <= arr[i - 1]) {
                start = i;
            }

            int currLen = i - start + 1;
            if (currLen > maxLen) {
                maxLen = currLen;
                bestStart = start;
            }
        }

        ArrayList<Integer> result = new ArrayList<>();
        for (int i = bestStart; i < bestStart + maxLen; i++) {
            result.add(arr[i]);
        }

        return result;
    }
}
