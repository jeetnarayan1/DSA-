class Solution {
    public int inversionCount(int arr[]) {
        // code here
        return mergeSort(arr,0,arr.length-1);
    }
    public int mergeSort(int arr[], int l, int r) {
        int cnt = 0;
        if(l >= r) return cnt;
        int mid = (l + r)/2;
        cnt += mergeSort(arr,l,mid);
        cnt += mergeSort(arr,mid+1,r);
        cnt += merge(arr,l,mid,r);
        
        return cnt;
    }


    public int merge(int arr[],int l,int mid,int r){
        
        int n = r - l + 1;
        int[] temp = new int[n];

        int left = l;
        int right = mid+1;
        int k = 0;
        int cnt = 0;
        while(left <= mid && right <= r){
            if(arr[left] <= arr[right])  {
                temp[k] = arr[left];
                left++;
            }
            else {
                
                temp[k] = arr[right];
                cnt += (mid - left + 1);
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
        return cnt;
    }
}