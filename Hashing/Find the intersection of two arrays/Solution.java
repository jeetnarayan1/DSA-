
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/*class Solution {
    public ArrayList<Integer> intersect(int[] a, int[] b) {
        // code here
        Set<Integer> setA = new HashSet<>();
        for(int ele : a){
            setA.add(ele);
        }
        
        Set<Integer> setB = new HashSet<>();
        ArrayList<Integer> ans = new ArrayList<>();
        
        for(int ele : b){
            if(setA.contains(ele) && !setB.contains(ele)){
                setB.add(ele);
                ans.add(ele);
            }
        }
        return ans;
    }
}*/


class Solution {
    public ArrayList<Integer> intersect(int[] a, int[] b) {
        // code here
        Set<Integer> setA = new HashSet<>();
        for(int ele : a){
            setA.add(ele);
        }
        
        
        ArrayList<Integer> ans = new ArrayList<>();
        
        for(int ele : b){
            if(setA.contains(ele)){
                ans.add(ele);
                setA.remove(ele);
            }
        }
        return ans;
    }
}