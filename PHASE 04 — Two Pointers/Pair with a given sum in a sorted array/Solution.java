class Solution {
    int countPairs(int arr[], int target) {
        int n = arr.length;
        int i = 0;
        int j= n-1;
        int count = 0;
        while(i < j){
           int sum = arr[i] + arr[j];
           if(sum < target) i++;
           else if(sum > target) j--;
           else{
               if(arr[i] == arr[j]){
                   int temp = j - i;
                   count += (temp *(temp+ 1))/2;
                   break;
               }
               else {
                   int left = 1, right = 1;
                   while(i < j && arr[i] == arr[i+1]){
                       left++;
                       i++;
                   }
                   while(i < j && arr[j] == arr[j-1]){
                       right++;
                       j--;
                   }
                   count += left * right;
                   i++;
                   j--;
               }
           }
        }
        return count;
    }
}