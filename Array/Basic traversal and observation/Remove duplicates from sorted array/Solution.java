class Solution {
    ArrayList<Integer> removeDuplicates(int[] arr) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(arr[0]);
        int n = arr.length;
        int j = 1;
        while(j < n){
            if(arr[j] != arr[j-1]) ans.add(arr[j]);
            j++;
        }
        return ans;
    }
}
