class Solution {
    public void mergeSort(int arr[], int l, int r) {
        // code here
        if(l >= r) return;
        int mid = (l + r)/2;
        mergeSort(arr,l,mid);
        mergeSort(arr,mid+1,r);
        merge(arr,l,mid,r);
    }
    
    
    public void merge(int arr[],int l,int mid,int r){
        int n = r - l + 1;
        int[] temp = new int[n];
        
        int left = l;
        int right = mid+1;
        int k = 0;
        while(left <= mid && right <= r){
            if(arr[left] <= arr[right])  {
                temp[k] = arr[left];
                left++;
            }
            else {
                temp[k] = arr[right];
                right++;
            }
            k++;
        }
        
        while(left <= mid){
            temp[k++] = arr[left++];
        }
        while(right <= r){
            temp[k++] = arr[right++];
        }
        
        for(int i = l; i <= r; i++){
            arr[i] = temp[i - l];
        }
    }
}