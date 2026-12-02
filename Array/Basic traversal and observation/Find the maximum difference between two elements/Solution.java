// for larger elemtn apper after smaller (j > i)
class Solution {
    public int maximumDifference(int[] arr) {
        int n = arr.length;
        int ans = -1;

        int mini = arr[0];
        for(int i = 1; i < n; i++){
            if(arr[i] <= mini) mini = arr[i];
            else ans = Math.max(ans,arr[i] - mini);
        }
        return ans;
        
    }
}

// normal maximum element - minimum element 
int minEle = arr[0];
int maxEle = arr[0];
for (int i = 1; i < n; i++) {
    minEle = Math.min(minEle, arr[i]);
    maxEle = Math.max(maxEle, arr[i]);
}

return (maxEle - minEle);
