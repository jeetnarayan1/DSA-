class Solution {
    public boolean isSorted(int[] arr) {
        // code here
        for(int i = 0; i < arr.length-1; i++){
            if(arr[i] > arr[i+1]) return false;
        }
        return true;
    }
}

// Agar koi bhi element pichhle se chhota ho jaye to false in ascending order,  
// vice versa for decending 
// loop n-2 times
