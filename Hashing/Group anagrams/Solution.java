import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

class Solution {
    public ArrayList<ArrayList<String>> anagrams(String[] arr) {
        // code here
        ArrayList<ArrayList<String>> ans = new ArrayList<>();
        HashMap<String,ArrayList<String>> map = new HashMap<>();
        
        for(String s : arr){
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(s);
        }
        for(String st : map.keySet()){
            ans.add(map.get(st));
        }
        
        return ans;
    }
}

/*class Solution {
    public ArrayList<ArrayList<String>> anagrams(String[] arr) {
        // code here
        ArrayList<ArrayList<String>> ans = new ArrayList<>();
        HashMap<String,ArrayList<String>> map = new HashMap<>();
         
        for(String s : arr){
            String key = getHash(s);
            
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(s);
        }
        
        for(String key : map.keySet()){
            ans.add(map.get(key));
        }
        return ans;
        
    }
    public String getHash(String s){
        int[] count = new int[26];
        for(char c : s.toCharArray()){
            count[c - 'a']++;
        }
        StringBuilder sb = new StringBuilder();
        for(int val : count) sb.append(val).append('#');
        
        return sb.toString();
    }
    
}*/

/* public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] count = new char[26];
            for (int i = 0; i < s.length(); i++) {
                count[s.charAt(i) - 'a']++;
            }
            
            String key = new String(count);

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(s);
        }

        return new ArrayList<>(map.values());
    } */