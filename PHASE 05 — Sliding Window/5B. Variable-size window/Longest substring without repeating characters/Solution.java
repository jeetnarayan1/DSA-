class Solution {
    public int longestUniqueSubstr(String s) {
        // code here
        boolean[] check = new boolean[26];
        int n = s.length();
        int i = 0;
        int j = 0;
        int res = 0;
        while(j < n){
            char ch = s.charAt(j);
            if(!check[ch - 'a']){
                check[ch - 'a'] = true;
                res = Math.max(res,j - i + 1);
                j++;
            }
            else{
                char c = s.charAt(i);
                check[c - 'a'] = false;
                i++;
            }
            
        }
        return res;
    }
}
