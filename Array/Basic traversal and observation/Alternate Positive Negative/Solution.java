class Solution {
    public int[] rearrangeArray(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        int pos = 0;
        int neg = 1;

        for (int i = 0; i < n; i++) {
            int val = arr[i];
            if (val >= 0) {
                ans[pos] = val;
                pos += 2;
            } else {
                ans[neg] = val;
                neg += 2;
            }
        }
        return ans;
    }
}
