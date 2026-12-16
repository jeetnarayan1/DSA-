## Find All Anagrams in a String (Fixed-Size Sliding Window + Frequency Array + Deficit Counter `cnt`)

- **Trigger (Pehchan):**
  Text string (`txt`) ke andar pattern string (`pat`) ke **sabhi anagrams** ke starting indices nikaalne hon (`window length == pat.length` aur character frequency exact match ho) -> **Fixed-Size Sliding Window + `freq[26]` Array + Distinct Unmatched/Deficit Counter `cnt`** (`pat` ke unique chars ke liye `cnt++` aur `freq[idx]++` karna; `j` se right char ka `freq[rightIdx]--` aur `0` hone par `cnt--` karna; window size `k` banne par `cnt == 0` ho toh `i` add karna, aur left char `i` ko slide karte waqt `freq[leftIdx] == 0` hone par `cnt++` aur `freq[leftIdx]++` karke `i++`, `j++` karna).

- **Variables:**
  - `k`: pattern string `pat` ki length (`pat.length()`), jo fixed window size bhi hai.
  - `n`: input text string `txt` ki length (`txt.length()`).
  - `ans`: `List<Integer>` jisme valid anagram windows ke starting indices `i` store hote hain.
  - `freq`: `int[26]` frequency difference array (`'a'` se `'z'` ke liye); positive value ka matlab hai ki abhi itne characters ki zaroorat (`deficit`) baaki hai, aur negative value ka matlab hai ki window mein wo character extra (`surplus`) hai.
  - `cnt`: un distinct characters ki count jinki `freq[idx]` abhi `0` nahi hui hai (shuru mein `pat` ke unique characters ki ginti; jab sabhi characters ki net balance `0` ho jaati hai tab `cnt == 0` hota hai).
  - `i`: current sliding window ka left/start index (`0` se shuru).
  - `j`: current sliding window ka right/end index (`0` se `n - 1` tak).
  - `rightIdx`: window mein aane wale naye character `txt.charAt(j) - 'a'` ka `0..25` index.
  - `leftIdx`: window se bahar jaane wale purane character `txt.charAt(i) - 'a'` ka `0..25` index.

- **Core Logic:**
  - Agar `k > n` ho, toh `txt` mein length `k` ka koi substring nahi ban sakta—turant empty `ans` return karte hain.
  - Pehle `pat` ke characters par loop chala kar `freq[idx]` badhate hain; jab `freq[idx]` `0` se `1` hota hai toh `cnt++` karte hain (`cnt` = `pat` ke distinct characters ki संख्या).
  - Ab `i = 0, j = 0` se `while (j < n)` loop chalate hain:
    - Right character `rightIdx = txt.charAt(j) - 'a'` ko window mein laate hain: `freq[rightIdx]--` karte hain, aur agar is decrement ke baad `freq[rightIdx] == 0` ho jaaye toh `cnt--` karte hain.
    - Agar current window ki length `j - i + 1 < k` ho, toh window abhi incomplete hai—sirf `j++` karte hain.
    - Warna (`j - i + 1 == k`, window complete hai):
      - Agar `cnt == 0` ho, toh har character ki frequency `pat` se exact match kar rahi hai—`ans.add(i)` karte hain.
      - Ab window ko ek step aage khiskane ke liye left character `leftIdx = txt.charAt(i) - 'a'` ko window se nikaalte hain: nikaalne se pehle agar `freq[leftIdx] == 0` tha toh iske jaane se balance bigadega, isliye `cnt++` karte hain, phir `freq[leftIdx]++` karte hain, aur `i++`, `j++` badhate hain.
  - Loop khatam hone par `ans` return kar dete hain.

- **Edge Cases:**
  - `k > n` ho (jaise `txt = "ab"`, `pat = "abc"`) -> turant empty list `[]` return hoti hai.
  - Overlapping anagrams hon (jaise `txt = "abab"`, `pat = "ab"`) -> `i = 0` (`"ab"`) aur `i = 2` (`"ab"`) ke saath-saath `i = 1` (`"ba"`) bhi match hokar `[0, 1, 2]` return hota hai.
  - `pat` ya `txt` mein repeated characters hon (jaise `txt = "aaab"`, `pat = "aa"`) -> `freq` array aur `cnt == 0` condition multiple occurrences ko accurately track karte hain.

- **Time & Space Complexity:**
  Time: `O(N + K)` (jahan `N = txt.length()` aur `K = pat.length()`; `pat` par `K` steps aur `txt` par `j` ke `N` steps lagte hain, har operation `O(1)` hai) | Space: `O(1)` auxiliary space (`freq` array ka size fixed `26` hai aur baaki variables constant hain; output list `ans` mein `O(N)` indices aa sakte hain).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` (`0` se `n - k`) se length `k` ka substring nikaal kar uski frequency/sorted form ko `pat` se compare karna (`O(N * K)`).
2. **Bottleneck:**
   Har window ke liye poore `k` length ke characters dobara count ya compare karne se `O(N * K)` time lagta tha.
3. **Optimization:**
   Fixed `26`-sized `freq` array aur `cnt` counter ke saath sliding window mein `O(1)` add/remove updates karne se har window ka anagram check `O(1)` mein ho jaata hai aur overall time `O(N)` (with `O(1)` auxiliary space) reh jaata hai.