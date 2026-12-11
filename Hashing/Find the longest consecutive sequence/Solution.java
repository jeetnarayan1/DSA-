import java.util.HashSet;

class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int val : nums) set.add(val);
        int res = 0;
        for(int val : set){
            
            
            if(!set.contains(val - 1)){
                int count = 0, curr = val;
                while(set.contains(curr)){
                    count++;
                    curr++;
                }
                res = Math.max(res,count);
            } 
        }
        return res;
    }
}