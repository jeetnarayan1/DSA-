import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findAnagrams(String txt, String pat) {
        int k = pat.length();
        int n = txt.length();
        List<Integer> ans = new ArrayList<>();
        if (k > n) return ans;

        int[] freq = new int[26];
        int cnt = 0;

        for (int i = 0; i < k; i++) {
            int idx = pat.charAt(i) - 'a';
            if (freq[idx] == 0) cnt++; 
            freq[idx]++;
        }

        int i = 0, j = 0;
        while (j < n) {
            int rightIdx = txt.charAt(j) - 'a';
            freq[rightIdx]--;
            if (freq[rightIdx] == 0) cnt--;

            if (j - i + 1 < k) {
                j++;
            } else {
                if (cnt == 0) ans.add(i);

                int leftIdx = txt.charAt(i) - 'a';
                if (freq[leftIdx] == 0) cnt++;
                freq[leftIdx]++;

                i++;
                j++;
            }
        }
        return ans;
    }
}