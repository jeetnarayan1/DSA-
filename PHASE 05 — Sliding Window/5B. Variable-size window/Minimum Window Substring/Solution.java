class Solution {
    public String minWindow(String s, String p) {
        if (s.length() < p.length()) return "";

        int[] freq = new int[256];

        for (char c : p.toCharArray()) {
            freq[c]++;
        }

        int left = 0, right = 0;
        int count = p.length();
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        while (right < s.length()) {
            char rc = s.charAt(right);

            if (freq[rc] > 0) count--;
            freq[rc]--;
            right++;

            while (count == 0) {
                if (right - left < minLen) {
                    minLen = right - left;
                    start = left;
                }

                char lc = s.charAt(left);
                freq[lc]++;
                if (freq[lc] > 0) count++;

                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);    
    }
}