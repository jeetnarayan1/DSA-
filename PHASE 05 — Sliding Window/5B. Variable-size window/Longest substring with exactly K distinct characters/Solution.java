class Solution {
    public int longestKSubstr(String s, int k) {
        // code here
        int n = s.length();
        int i = 0, j = 0;
        int maxi = -1;
        int[] freq = new int[26];
        int cnt = 0;
        while(j < n){
            char ch = s.charAt(j);
            freq[ch - 'a']++;
            if(freq[ch - 'a'] == 1) cnt++;
            
            while(cnt > k){
                char c = s.charAt(i);
                freq[c - 'a']--;
                if(freq[c - 'a'] == 0) cnt--;
                i++;
            }
            if(cnt == k) maxi = Math.max(maxi,j - i + 1);
            j++;
        }
        return maxi;
    }
}