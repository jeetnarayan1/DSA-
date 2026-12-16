import java.util.ArrayList;
import java.util.List;

class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        int n = arr.length;
        List<Integer> ans = new ArrayList<>();
        int firstIndx = 0;
        for(int i = k - 1; i  < n; i++){
            while(firstIndx < i && ((firstIndx <= i - k) || 
                arr[firstIndx] >= 0)){
                    firstIndx++;
            }
            
            if(firstIndx < n && arr[firstIndx] < 0){
                ans.add(arr[firstIndx]);
            }
            else ans.add(0);
        }
        return ans;
    }
}