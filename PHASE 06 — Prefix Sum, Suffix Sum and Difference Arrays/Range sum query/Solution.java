import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> querySum(int[] arr, int[][] queries) {
        // cod here
        int n = arr.length;
        ArrayList<Integer> ans = new ArrayList<>();
        int[] temp = new int[n];
        temp[0] = arr[0];
        for(int i = 1; i < n; i++){
            temp[i] = arr[i] + temp[i-1];
        }
        
        for(int i = 0; i < queries.length; i++){
            int start = queries[i][0];
            int end = queries[i][1];
            if(start == 1) ans.add(temp[end-1]);
            else ans.add(temp[end - 1] - temp[start - 2]);
        }
        return ans;
    }
}