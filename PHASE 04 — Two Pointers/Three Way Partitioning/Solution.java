class Solution {
    public void threeWayPartition(int arr[], int a, int b) {
        // code here
        int n = arr.length;
        int low = 0;
        int mid = 0;
        int high = n - 1;
        
        while(mid <= high){
            if(arr[mid] < a) swap(arr,low++,mid++);
            else if(arr[mid] > b) swap(arr,mid,high--);
            else{
                mid++;
            }
        }
    }
    public void swap(int arr[],int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}