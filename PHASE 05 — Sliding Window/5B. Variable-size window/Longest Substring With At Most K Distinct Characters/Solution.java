class Solution {
    public int longestAtMostKSubstr(String s, int k) {
        int n = s.length();
        int i = 0, j = 0;
        int maxi = 0; // -1 ki jagah 0 karein
        int[] freq = new int[26];
        int cnt = 0;

        while (j < n) {
            char ch = s.charAt(j);
            freq[ch - 'a']++;
            if (freq[ch - 'a'] == 1) cnt++;

            while (cnt > k) {
                char c = s.charAt(i);
                freq[c - 'a']--;
                if (freq[c - 'a'] == 0) cnt--;
                i++;
            }

            // Yahan cnt <= k (ya bina if ke bhi chalega)
            if (cnt <= k) maxi = Math.max(maxi, j - i + 1);
            j++;
        }
        return maxi;
    }
}