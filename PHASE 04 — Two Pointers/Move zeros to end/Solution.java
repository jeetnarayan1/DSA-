class Solution {
    public void moveZeroes(int[] arr) {
        int n = arr.length;
        int pointer = 0;
        
        for(int i = 0; i < n; i++){
            if(arr[i] != 0){
                int temp = arr[pointer];
                arr[pointer] = arr[i];
                arr[i] = temp;
                pointer++;
            }
        }
    }
}