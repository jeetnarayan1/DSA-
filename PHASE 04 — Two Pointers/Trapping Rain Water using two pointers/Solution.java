class Solution {
    public int maxWater(int arr[]) {
        // code here
        int n = arr.length;
        if(n == 1 || n == 2) return 0;
        int lMax = arr[0];
        int rMax = arr[n-1];
        int i = 1, j = n-2;
        int water = 0;
        while(i <= j){
            if(lMax <= rMax){
                water += Math.max(0,lMax-arr[i]);
                lMax = Math.max(arr[i],lMax);
                i++;
            }
            else{
                water += Math.max(0,rMax - arr[j]);
                rMax = Math.max(arr[j],rMax);
                j--;
            }
            
        }
        return water;
        
    }
}