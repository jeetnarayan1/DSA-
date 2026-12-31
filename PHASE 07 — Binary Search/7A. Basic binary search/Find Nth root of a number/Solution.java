class Solution {
    public int nthRoot(int n, int m) {
        // code here
        if(m == 0) return 0;
        if(n == 0) return m;
        int low = 1;
        int high = m;
        
        while(low <= high){
            int mid = low + (high - low)/2;
            int val = power(mid,m,n);
            
            if(val == m) return mid;
            else if(val < m) low = mid + 1;
            else high = mid - 1;
            
        }
        return -1;
    }
    public int power(int base,int number,int power){
        int res = 1;
        for(int i = 1; i <= power; i++){
            res *= base;
            if(res > number) return res;
        }
        return res;
    }
}