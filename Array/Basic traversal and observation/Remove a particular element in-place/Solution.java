class Solution {
    public int removeElement(int[] arr, int val) {
        int n = arr.length;
        if(n == 0) return 0;
        int k = 0;

        int pointer = 0;
        for(int i = 0; i < n; i++){
            if(arr[i] != val){
                int temp = arr[i];
                arr[i] = arr[pointer];
                arr[pointer] = temp;
                pointer++;
                k++;
            }
        }
        return k;
    }
}
