## Longest Substring With Exactly K Distinct Characters (Variable-Size Sliding Window + Frequency Array)

- **Trigger (Pehchan):**
  Lowercase English string `s` mein aise substring ki **maximum length** (`maxi`) nikaalni ho jisme **exact `k` distinct (unique) characters** hon, aur agar aisa koi substring na ho toh **`-1`** return karna ho -> **Variable-Size Sliding Window (`i` left, `j` right) + `freq[26]` Array + Distinct Character Counter `cnt`** (`freq[ch - 'a']++` aur `== 1` par `cnt++`; jab `cnt > k` ho tab `freq[c - 'a']--`, `== 0` par `cnt--`, aur `i++` se window shrink karna; jab `cnt == k` ho tab `maxi = Math.max(maxi, j - i + 1)` update karna).

- **Variables:**
  - `n`: input string `s` ki length (`s.length()`).
  - `i`: sliding window ka left/start pointer (`0` se shuru; jab distinct characters `k` se zyada ho jaayein toh window shrink karne ke liye aage badhta hai).
  - `j`: sliding window ka right/end pointer (`0` se `n - 1` tak window expand karne ke liye aage badhta hai).
  - `maxi`: abhi tak milne wale exact `k`-distinct-character substring ki maximum length (`-1` se initialized taaki koi valid substring na mile toh `-1` return ho).
  - `freq`: `int[26]` frequency array jo current window `[i .. j]` mein `'a'` (`0`) se `'z'` (`25`) tak ke har character ki count store karta hai.
  - `cnt`: current window `[i .. j]` mein maujood **distinct characters** ki संख्या (`freq[idx]` ke `0 -> 1` hone par badhta hai aur `1 -> 0` hone par ghatta hai).
  - `ch`: `s.charAt(j)` par maujood naya incoming character.
  - `c`: `s.charAt(i)` par maujood outgoing left character jo window shrink karte waqt hataya jaata hai.

- **Core Logic:**
  - `i = 0, j = 0, maxi = -1, cnt = 0` aur `int[] freq = new int[26]` se shuru karke `while (j < n)` loop chalate hain.
  - Har step mein `ch = s.charAt(j)` ko window mein add karte hain:
    - `freq[ch - 'a']++` karte hain; agar `freq[ch - 'a'] == 1` ho jaaye (matlab ye naya distinct character aaya hai), toh `cnt++` karte hain.
  - Agar `cnt > k` ho jaaye, toh window mein distinct characters limit se zyada hain—isliye jab tak `cnt > k` rahe tab tak left se shrink karte hain:
    - `c = s.charAt(i)` nikaalte hain, `freq[c - 'a']--` karte hain, agar `freq[c - 'a'] == 0` ho jaaye toh `cnt--` karte hain, aur `i++` badhate hain.
  - Shrink karne ke baad agar `cnt == k` ho, toh current window `[i .. j]` mein exact `k` distinct characters hain—`maxi = Math.max(maxi, j - i + 1)` se maximum length update karte hain.
  - Har iteration ke aakhir mein `j++` karke right pointer aage badhate hain.
  - Loop khatam hone par `maxi` return kar dete hain.

- **Edge Cases:**
  - String mein total distinct characters `k` se kam hon (jaise `s = "aabacbebebe"`, `k = 8`) -> `cnt` kabhi `k` tak nahi pahunchega aur `-1` return hoga.
  - `k == 1` ho -> kisi bhi single repeated character wale substring (jaise `"aaa"`) mein `cnt == 1` rahega aur maximum length `3` aayegi.
  - `k > 26` ho -> lowercase English letters ke liye maximum `26` distinct characters hi ho sakte hain, `cnt` kabhi `k` nahi hoga aur `-1` return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (`j` `0` se `n - 1` tak `N` baar chalta hai aur `i` bhi poore string mein maximum `N` baar aage badhta hai; har character `freq` mein once increment aur at most once decrement hota hai) | Space: `O(1)` (`freq` array ka size fixed `26` hai aur baaki variables constant hain).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` (`0` se `n - 1`) aur ending index `j` (`i` se `n - 1`) ke liye substring ke distinct characters ginna (`HashSet` ya frequency array se) aur `distinct == k` hone par `j - i + 1` ka maximum lena (`O(N^2)` / `O(N^3)`).
2. **Bottleneck:**
   Har substring ke liye distinct count ko dobara calculate karne se `O(N^2)` / `O(N^3)` time lagta tha.
3. **Optimization:**
   Variable-size sliding window (`i`, `j`) ke saath `freq[26]` array aur `cnt` counter rakhne se `O(N)` time aur `O(1)` space mein exact `k` distinct characters wale longest substring ki length mil jaati hai.