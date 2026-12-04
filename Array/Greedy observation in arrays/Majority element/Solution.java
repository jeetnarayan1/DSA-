class Solution {
    public int majorityElement(int arr[]) {
        // code here
        int candidate = -1;
        int count = 0;
        int n = arr.length;
        for(int ele : arr){
            if(count == 0){
                candidate = ele;
                count = 1;
            }
            else if(ele == candidate){
                count++;
            }
            else{
                count--;
            }
        }
        count = 0;
        for(int ele : arr){
            if(ele == candidate) count++;
        }
        if(count > n/2) return candidate;
        else return -1;
    }
}
