class Solution {
    public int maxLen(int[] arr) {
        // code here
        int n = arr.length;
        if(n == 0) return 0;
        int length = 0;
        
        for(int i = 0; i < n; i++){
            int zeroCount = 0;
            int oneCount = 0;
            
            for(int j = i; j < n; j++){
                if(arr[j] == 0) zeroCount++;
                else oneCount++;
                
                if(zeroCount == oneCount){
                    int currLength = j - i + 1;
                    length = Math.max(currLength,length);
                }
            }
        }
        return length;
    }
}
