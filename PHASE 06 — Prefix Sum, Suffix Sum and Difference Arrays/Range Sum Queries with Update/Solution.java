import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> rangeSumQueries(int[] arr, int[][] queries) {
        // code here
        int n = arr.length;
        int[] prefix = new int[n];
        prefix[0] = arr[0];
        for(int i = 1; i < n; i++){
            prefix[i] = arr[i] + prefix[i-1];
        }
        ArrayList<Integer> ans = new ArrayList<Integer>();
        for(int[] query : queries){
            if(query[0] == 1){
                int l = query[1];
                int r = query[2];
                
                if(l > 0) ans.add(prefix[r] - prefix[l-1]);
                else ans.add(prefix[r]);
            }
            else {
                int index = query[1];
                int value = query[2];
                
                arr[index] = value;
                for (int i = index; i < n; i++) {
                    prefix[i] = arr[i];
                    if (i > 0) {
                        prefix[i] += prefix[i - 1];
                    }
                }
            }
        }
        return ans;
    }
}