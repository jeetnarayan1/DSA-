import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> diffArray(int[] arr, int[][] opr) {
        // code here
        int n = arr.length;

        for (int i = n - 1; i > 0; i--) {
            arr[i] -= arr[i - 1];
        }

        for (int[] q : opr) {
            int l = q[0], r = q[1], v = q[2];

            arr[l] += v;
            if (r + 1 < n) arr[r + 1] -= v;
        }

        for (int i = 1; i < n; i++) {
            arr[i] += arr[i - 1];
        }

        ArrayList<Integer> ans = new ArrayList<>();
        for (int num : arr) 
            ans.add(num);
        

        return ans;
    }
}
