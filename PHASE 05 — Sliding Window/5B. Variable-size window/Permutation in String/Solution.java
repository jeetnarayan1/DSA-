import java.util.Arrays;

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length(), n2 = s2.length();
        if (n1 > n2) return false;

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for (int i = 0; i < n1; i++) {
            freq1[s1.charAt(i) - 'a']++;
            freq2[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(freq1, freq2)) return true;
      
        for (int r = n1; r < n2; r++) {
            freq2[s2.charAt(r) - 'a']++;          
            freq2[s2.charAt(r - n1) - 'a']--;    

            if (Arrays.equals(freq1, freq2)) return true;
        }

        return false;
    }
}