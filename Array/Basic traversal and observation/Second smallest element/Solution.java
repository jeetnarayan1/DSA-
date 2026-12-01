class Solution {
    public int SecondSmallest(int[] arr) {
        // code here
        
        
        int n = arr.length;
        
        int smallest = arr[0];
        int secondSmallest = Integer.MAX_VALUE;
        
        for(int i = 1; i < n; i++){
            if(arr[i] < smallest){
                secondSmallest = smallest;
                smallest = arr[i];
            }
            
            else if(arr[i] < secondSmallest && arr[i] > smallest){
                secondSmallest = arr[i];
            }
        }
        if(secondSmallest == Integer.MAX_VALUE){
            return secondSmallest;
        }
        return secondSmallest;
    }
}
