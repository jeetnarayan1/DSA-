
import java.util.HashMap;
import java.util.Map;

class Solution{
    public static int countEqual012(int[] arr) {
        int ans = 0;
        int c0 = 0, c1 = 0, c2 = 0;

        String key = (c1-c0) +"#" +(c2-c1);
        Map<String,Integer> map = new HashMap<>();
        map.put(key, 1);

        for(int ele : arr){
            if(ele == 0) c0++;
            else if(ele == 1) c1++;
            else c2++;

            key = (c1-c0) +"#"+(c2-c1);
            ans += map.getOrDefault(key, 0);

            map.put(key, map.getOrDefault(key, 0)+1);
        }
        return ans;
    }
}