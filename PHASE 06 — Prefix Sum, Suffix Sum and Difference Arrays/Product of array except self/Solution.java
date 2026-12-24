class Solution {
    public static int[] productExceptSelf(int arr[]) {
        // code here
        int n = arr.length;
        int zeros = 0,indx = -1,prod = 1;
        
        for(int i = 0; i < n; i++){
            if(arr[i] == 0){
                zeros++;
                indx = i;
            }
            else prod *= arr[i];
        }
        
        int[] res = new int[n];
        for(int i = 0; i < n; i++){
            if(zeros == 0){
                res[i] = prod/arr[i];
            }
            else if(zeros == 1){
                res[indx] = prod;
                break;
            }
        }
        return res;
    }
}