import java.util.HashMap;

class Solution {
    public int countAtMostK(int arr[], int k) {
        // code here
        int n = arr.length;
        int i = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        int count = 0;
        for(int j = 0; j < n; j++){
            map.put(arr[j],map.getOrDefault(arr[j],0) + 1);
            
            while(map.size() > k){
                map.put(arr[i],map.get(arr[i]) - 1);
                if(map.get(arr[i]) == 0) map.remove(arr[i]);
                i++;
            }
            
            count += j - i + 1;
        }
        return count;
    }
}