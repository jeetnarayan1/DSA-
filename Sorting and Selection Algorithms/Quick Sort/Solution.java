class Solution {
    public void quickSort(int[] arr, int low, int high) {
        // code here
        if(low < high){
            int pivot = partition(arr,low,high);
            quickSort(arr,low,pivot-1);
            quickSort(arr,pivot+1,high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        // code here
        int pivot = arr[high];
        int i = low - 1;
        for(int j = low; j < high; j++){
            if(arr[j] <= pivot){
                i++;
                swap(arr,i,j);
            }
        }
        swap(arr,i+1,high);
        return i+1;
    }
    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

// private static int partition(int[] arr, int low, int high) {
//         int pivot = arr[low]; // First element as pivot
//         int i = low;
//         int j = high;

//         // Jab tak i aur j cross na karein tab tak loop chalega
//         while (i <= j) {
//             // Left se pivot se bada ya barabar element dhoondhein
//             while (arr[i] < pivot) {
//                 i++;
//             }

//             // Right se pivot se chhota ya barabar element dhoondhein
//             while (arr[j] > pivot) {
//                 j--;
//             }

//             // Agar abhi bhi i <= j hai, toh swap karke pointers aage badhayein
//             if (i <= j) {
//                 swap(arr, i, j);
//                 i++;
//                 j--;
//             }
//         }

//         // Loop khatam hone par j hi partition index hota hai
//         return j;
//     }