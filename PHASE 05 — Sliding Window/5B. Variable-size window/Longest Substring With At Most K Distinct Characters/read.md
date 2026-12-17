## Longest Substring With At Most K Distinct Characters (Variable-Size Sliding Window + Frequency Array)

- **Trigger (Pehchan):**
  Lowercase English string `s` mein aise substring ki **maximum length** (`maxi`) nikaalni ho jisme **zyada se zyada `k` (`<= k`) distinct (unique) characters** hon -> **Variable-Size Sliding Window (`i` left, `j` right) + `freq[26]` Array + Distinct Character Counter `cnt` + Update On Every Valid Window (`cnt <= k`)** (`freq[ch - 'a']++` aur `== 1` par `cnt++`; jab `cnt > k` ho tab `freq[c - 'a']--`, `== 0` par `cnt--`, aur `i++` se window shrink karna; jab `cnt <= k` ho tab `maxi = Math.max(maxi, j - i + 1)` update karna).

- **Variables:**
  - `n`: input string `s` ki length (`s.length()`).
  - `i`: sliding window ka left/start pointer (`0` se shuru; jab distinct characters `k` se zyada ho jaayein toh window shrink karne ke liye aage badhta hai).
  - `j`: sliding window ka right/end pointer (`0` se `n - 1` tak window expand karne ke liye aage badhta hai).
  - `maxi`: abhi tak milne wale at-most-`k`-distinct-character substring ki maximum length (`0` se initialized; `<= k` constraint mein empty/non-negative length ke liye `0` suitable rehta hai).
  - `freq`: `int[26]` frequency array jo current window `[i .. j]` mein `'a'` (`0`) se `'z'` (`25`) tak ke har character ki count store karta hai.
  - `cnt`: current window `[i .. j]` mein maujood **distinct characters** ki संख्या (`freq[idx]` ke `0 -> 1` hone par badhta hai aur `1 -> 0` hone par ghatta hai).
  - `ch`: `s.charAt(j)` par maujood naya incoming character.
  - `c`: `s.charAt(i)` par maujood outgoing left character jo window shrink karte waqt hataya jaata hai.

- **Core Logic:**
  - `n = s.length()`, `i = 0, j = 0, maxi = 0, cnt = 0`, aur `int[] freq = new int[26]` se shuru karke `while (j < n)` loop chalate hain.
  - Har step mein `ch = s.charAt(j)` ko window mein add karte hain:
    - `freq[ch - 'a']++` karte hain; agar `freq[ch - 'a'] == 1` ho jaaye (matlab ye naya distinct character aaya hai), toh `cnt++` karte hain.
  - Agar `cnt > k` ho jaaye, toh distinct characters `k` ki limit se zyada hain—isliye jab tak `cnt > k` rahe tab tak left end se shrink karte hain:
    - `c = s.charAt(i)` nikaalte hain, `freq[c - 'a']--` karte hain, agar `freq[c - 'a'] == 0` ho jaaye toh `cnt--` karte hain, aur `i++` badhate hain.
  - Shrink karne ke baad agar `cnt <= k` ho (jo `while (cnt > k)` ke baad hamesha true hota hai jab `k >= 0`), toh current window `[i .. j]` valid hai—`maxi = Math.max(maxi, j - i + 1)` se maximum length update karte hain.
  - Har iteration ke aakhir mein `j++` karke right pointer aage badhate hain.
  - Loop khatam hone par `maxi` return kar dete hain.

- **Edge Cases:**
  - `k <= 0` ho -> kisi bhi non-empty character ke aate hi `cnt` `>= 1 > k` hoga, `i` `j + 1` tak aage badh jaayega, `j - i + 1` `0` hoga, aur `0` return hoga.
  - `k >= 26` ho -> lowercase letters mein distinct count kabhi `26` se zyada nahi hoga, `cnt > k` kabhi true nahi hoga, aur poore string ki length `n` return hogi.
  - Empty string `""` ho -> loop nahi chalega aur `0` return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (`j` `0` se `n - 1` tak `N` baar chalta hai aur `i` bhi poore string mein maximum `N` baar aage badhta hai; har character `freq` mein once increment aur at most once decrement hota hai) | Space: `O(1)` (`freq` array ka size fixed `26` hai aur baaki variables constant hain).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` (`0` se `n - 1`) aur ending index `j` (`i` se `n - 1`) ke liye substring ke distinct characters ginna aur `distinct <= k` hone par `j - i + 1` ka maximum lena (`O(N^2)` / `O(N^3)`).
2. **Bottleneck:**
   Har substring ke liye distinct count ko dobara calculate karne se `O(N^2)` / `O(N^3)` time lagta tha, jabki exact-`k` variant ke muqable yahan `cnt == k` ke bajay `cnt <= k` par answer update hota hai.
3. **Optimization:**
   Variable-size sliding window (`i`, `j`) ke saath `freq[26]` array aur `cnt` counter rakhne se `O(N)` time aur `O(1)` space mein at-most-`k` distinct characters wale longest substring ki length mil jaati hai.