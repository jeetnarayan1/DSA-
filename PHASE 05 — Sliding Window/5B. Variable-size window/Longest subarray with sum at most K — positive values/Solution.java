class Solution{
    static int atMostSum(int[] arr, int k) {
    int n = arr.length;
    int sum = 0;
    int res = 0; 
    int i = 0, j = 0;

        while (j < n) {
            sum += arr[j]; 
        
            while (sum > k && i <= j) {
                sum -= arr[i];
                i++;
            }
       
            res = Math.max(res, j - i + 1);
            
            j++; 
        }
    return res;
    }
}