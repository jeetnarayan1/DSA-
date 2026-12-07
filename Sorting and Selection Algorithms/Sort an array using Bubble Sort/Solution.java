class Solution {
    public void bubbleSort(int[] arr) {
        // code here
        int n = arr.length;
        for(int i = n - 1; i >= 1; i--){
            boolean swaped = false;
            for(int j = 0; j < i; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swaped = true;
                }
            }
            if(!swaped) break;
        }
    }
}