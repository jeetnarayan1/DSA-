class Solution {
    public int findMin(int[] arr) {

        int n = arr.length;
        if (n == 1) return arr[0];
        
        int smallest = arr[0];
        
        for(int i = 1; i < n; i++){
            smallest = arr[i] < smallest ? arr[i] : smallest;
        }
        return smallest;
    }
}
