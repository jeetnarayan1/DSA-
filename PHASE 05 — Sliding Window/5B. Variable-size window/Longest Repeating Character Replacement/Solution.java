class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int l = 0, maxFreq = 0, maxLen = 0;
        char[] arr = s.toCharArray();
        for (int r = 0; r < arr.length; r++) {
            int idx = arr[r] - 'A';
            freq[idx]++;
            maxFreq = Math.max(maxFreq, freq[idx]);

            if (r - l + 1 - maxFreq > k) {
                freq[arr[l] - 'A']--;
                l++;
            }
            maxLen = Math.max(maxLen, r - l + 1);
        }
        return maxLen;
    }
}