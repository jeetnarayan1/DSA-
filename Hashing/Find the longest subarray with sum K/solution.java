import java.util.HashMap;
import java.util.Map;

class Solution{
    public int maxLen(int[] arr,int k){

    
    Map<Integer,Integer> map = new HashMap<>();
       map.put(0,-1);
       int res = 0;
       int prefixSum = 0;
       for(int i = 0; i < arr.length; i++){
           prefixSum += arr[i];
           if(map.containsKey(prefixSum - k)){
               int indx = map.get(prefixSum - k);
               res = Math.max(res, i - indx);
           } 
           map.putIfAbsent(prefixSum,i);
       }
       return res;
    }
}