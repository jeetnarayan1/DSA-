## Longest Repeating Character Replacement (Variable-Size Sliding Window + Frequency Array + `maxFreq` Trick)

- **Trigger (Pehchan):**
  Uppercase English string `s` mein **at most `k` characters** replace karke sabse bada same-character substring (`maxLen`) nikaalna ho (jaise LeetCode 424: *Longest Repeating Character Replacement*) -> **Variable-Size Sliding Window (`l`, `r`) + `freq[26]` Array + Window `maxFreq` + Replacement Budget Check (`windowLen - maxFreq > k`)** (har `r` par `freq[idx]++` aur `maxFreq` update karna; agar `(r - l + 1) - maxFreq > k` ho toh `freq[arr[l] - 'A']--` aur `l++` se window shrink karna; har step mein `maxLen = Math.max(maxLen, r - l + 1)` update karna).

- **Variables:**
  - `freq`: `int[26]` frequency array jo current window `[l .. r]` mein `'A'` (`0`) se `'Z'` (`25`) tak ke characters ki count store karta hai.
  - `l`: sliding window ka left/start pointer (`0` se shuru; replacements `k` se zyada hone par window shrink karne ke liye aage badhta hai).
  - `maxFreq`: abhi tak dekhi gayi kisi ek character ki maximum frequency (`0` se shuru; dhyaan rahe: ye strict current-window max nahi balki high-water mark hota hai, jisse `O(N)` time maintain rehta hai).
  - `maxLen`: abhi tak milne wale valid (`replacements needed <= k`) substring ki maximum length (`0` se shuru).
  - `arr`: `s.toCharArray()` se bana character array for fast index access.
  - `r`: sliding window ka right/end pointer (`0` se `arr.length - 1` tak expand hota hai).
  - `idx`: `arr[r] - 'A'` se calculate kiya gaya `0..25` character index.

- **Core Logic:**
  - `freq = new int[26]`, `l = 0`, `maxFreq = 0`, `maxLen = 0`, aur `arr = s.toCharArray()` initialize karte hain.
  - `for (int r = 0; r < arr.length; r++)` loop mein:
    - Current character `arr[r]` ka index `idx = arr[r] - 'A'` nikaal kar `freq[idx]++` karte hain.
    - `maxFreq = Math.max(maxFreq, freq[idx])` se highest frequency update karte hain.
    - Current window `[l .. r]` ki length `r - l + 1` hoti hai; isme sabhi chars ko dominant char banane ke liye `(r - l + 1) - maxFreq` replacements chahiye. Agar ye `> k` ho, toh `freq[arr[l] - 'A']--` karke `l++` se window ko ek step shrink karte hain.
    - `maxLen = Math.max(maxLen, r - l + 1)` se maximum valid window length update karte hain.
  - Loop khatam hone par `maxLen` return kar dete hain.

- **Edge Cases:**
  - `k >= s.length()` ho -> `windowLen - maxFreq` kabhi `k` se bada nahi hoga aur poori length `s.length()` return hogi.
  - `k == 0` ho -> kisi bhi mismatch par window shrink hoti rahegi aur longest identical-character run ki length return hogi.
  - Saare characters same hon (jaise `"AAAA"`, `k = 2`) -> `maxLen = 4` return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (`r` `0` se `N - 1` tak ek baar chalta hai, `l` bhi at most `N` baar aage badhta hai, aur `maxFreq` update `O(1)` hai—`freq` array ko dobara scan nahi karna padta) | Space: `O(1)` (`freq[26]` fixed size hai; `s.toCharArray()` `O(N)` temporary char array banata hai, jise `charAt` use karke avoid kiya ja sakta hai).

### The "Why" Check
1. **Brute Force:**
   Har `(l, r)` substring ke liye frequency count karke `(len - maxCountInWindow) <= k` check karna (`O(N^2)` ya `O(N^3)`).
2. **Bottleneck:**
   Har window ke liye `26` letters ka max dobara nikalne ya shrinking ke waqt `maxFreq` recalculate karne se extra overhead aata tha.
3. **Optimization:**
   `maxFreq` ko high-water mark ke roop mein rakhne se `windowLen - maxFreq > k` ke baad `l++` karte hi `maxLen` kabhi galat nahi badhta (kyunki better answer tabhi ban sakta hai jab `maxFreq` naye high ko cross kare), jisse `O(N)` time aur `O(1)` frequency space mein optimal answer mil jaata hai.