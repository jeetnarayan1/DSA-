
import java.util.ArrayList;
import java.util.Arrays;

// class Solution {
//     public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] arr) {
//         // Code here
//         int n = arr.length;
//         Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
//         ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        
//         for(int i = 0; i < n; i++){
//             int start = arr[i][0];
//             int end = arr[i][1];
            
//             if(!res.isEmpty() && end <= res.get(res.size() - 1).get(1))
//                 continue;
            
//             for(int j = i+1; j < n; j++){
//                 if(arr[j][0] <= end) {
//                     end = Math.max(arr[j][1] , end);
//                 }
//                 else break;
//             }
//             ArrayList<Integer> interval = new ArrayList<>();
//             interval.add(start);
//             interval.add(end);
//             res.add(interval);
//         }
//         return res;
//     }
// }

class Solution {
    public ArrayList<int[]> mergeOverlap(int[][] arr) {
        // Code here
        int n = arr.length,m = arr[0].length;
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
         ArrayList<int[]> res = new  ArrayList<>();
         int addArr[] = new int[2];
         addArr[0] = arr[0][0];
         addArr[1] = arr[0][1];
         res.add(addArr);
         for(int i = 1; i < n; i++){
             int[] last = res.get(res.size() -1);
             int[] curr = arr[i];
             if(curr[0] <= last[1]){
                last[1] = Math.max(curr[1],last[1]);
                 
             }
             else {
                 res.add(curr);
             }
         }
         return res;
    }
}