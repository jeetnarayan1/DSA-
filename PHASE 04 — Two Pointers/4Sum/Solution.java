/* class Solution {
    public ArrayList<ArrayList<Integer>> fourSum(int[] arr, int target) {
        // code here
        int n = arr.length;
        Set<ArrayList<Integer>> st = new HashSet<>();
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for(int i = 0; i < n-2; i++){
            for(int j = i + 1; j < n-1; j++){
                HashSet<Integer> set = new HashSet<>();
                for(int k = j + 1; k < n; k++){
                    int sum = arr[i] + arr[j] + arr[k];
                    int required = target - sum;
                    if(set.contains(required)){
                        ArrayList<Integer> temp = new ArrayList<>(
                            List.of(arr[i],arr[j],arr[k],required));
                        Collections.sort(temp);
                        st.add(temp);
                    }
                    set.add(arr[k]);
                }
            }
        }
        for(ArrayList<Integer> temp : st){
            ans.add(temp);
        }
        return ans;
    }
} */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();

        for(int i = 0; i < n-3; i++){
            if(i > 0 && nums[i] == nums[i-1]) continue;
            for(int j = i + 1; j < n-2; j++){
                if(j > i + 1 && nums[j] == nums[j-1]) continue;
                int k = j + 1;
                int l = n - 1;
                while(k  < l){
                    long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];
                    if(sum < target) k++;
                    else if(sum > target) l--;
                    else{
                        List<Integer> temp = List.of(nums[i],nums[j],nums[k],nums[l]);
                        ans.add(temp);
                        k++;
                        l--;
                        while(k < l && nums[k] == nums[k-1]) k++;
                        while(k < l && nums[l] == nums[l+1]) l--;
                    }
                }
            }
        }
        return ans;
    }
}