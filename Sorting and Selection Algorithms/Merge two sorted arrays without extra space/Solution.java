
import java.util.Arrays;

class Solution {
    public void mergeArrays(int a[], int b[]) {
        // code here
        int m = a.length;
        int n = b.length;
        
        int left = m-1;
        int right = 0;
        
        while(left >= 0 && right < n){
            if(a[left] > b[right]){
                int temp = a[left];
                a[left] = b[right];
                b[right] = temp;
                left--;
                right++;
            }
            else break;
        }
        Arrays.sort(a);
        Arrays.sort(b);
    }
}