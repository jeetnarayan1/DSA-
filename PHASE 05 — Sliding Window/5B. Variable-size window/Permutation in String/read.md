## Permutation in String (Fixed-Size Sliding Window + Dual Frequency Arrays)

- **Trigger (Pehchan):**
  Check karna ho ki string `s2` mein string `s1` ka **koi bhi permutation (anagram)** contiguous substring ke roop mein maujood hai ya nahi (jaise LeetCode 567: *Permutation in String*) -> **Fixed-Size Sliding Window + Dual `freq[26]` Arrays + `Arrays.equals()`** (`s1` aur `s2` ki pehli `n1` length ke liye `freq1` aur `freq2` bharna; match ho toh `true`; phir `r = n1` se `n2 - 1` tak `freq2[s2[r]]++` aur `freq2[s2[r - n1]]--` karke har window par `Arrays.equals(freq1, freq2)` check karna).

- **Variables:**
  - `n1`: pattern string `s1` ki length (`s1.length()`), jo fixed window size bhi hai.
  - `n2`: target string `s2` ki length (`s2.length()`).
  - `freq1`: `int[26]` frequency array jo `s1` ke characters (`'a'`–`'z'`) ki exact counts store karta hai.
  - `freq2`: `int[26]` frequency array jo `s2` ki current `n1`-length sliding window ke characters ki counts store karta hai.
  - `i`: initial `0 .. n1 - 1` loop ka index.
  - `r`: sliding window ka right/incoming index (`n1` se `n2 - 1` tak); outgoing element `r - n1` hota hai.

- **Core Logic:**
  - Agar `n1 > n2` ho, toh `s2` mein `s1` ki length ka koi substring nahi ban sakta—turant `false` return karte hain.
  - `0` se `n1 - 1` tak loop chala kar `freq1` (`s1` ke liye) aur `freq2` (`s2` ki pehli window ke liye) populate karte hain.
  - Agar `Arrays.equals(freq1, freq2)` true ho, toh pehli window hi valid permutation hai—`true` return karte hain.
  - Phir `r = n1` se `n2 - 1` tak loop mein window ko `1` step right slide karte hain:
    - Naye character `s2.charAt(r)` ke liye `freq2` mein `1` add karte hain.
    - Outgoing character `s2.charAt(r - n1)` ke liye `freq2` se `1` subtract karte hain.
    - Har slide ke baad `Arrays.equals(freq1, freq2)` true mile toh `true` return karte hain.
  - Koi window match na kare toh `false` return karte hain.

- **Edge Cases:**
  - `n1 > n2` ho (jaise `s1 = "abc"`, `s2 = "ab"`) -> turant `false` return hota hai.
  - `s1` aur `s2` equal length ke anagrams hon (jaise `"ab"`, `"ba"`) -> initial `Arrays.equals(freq1, freq2)` par hi `true` return hota hai.
  - Repeated characters hon (jaise `s1 = "aab"`, `s2 = "eidbaaoo"`) -> exact multiplicity `freq1` vs `freq2` se verify hoti hai.

- **Time & Space Complexity:**
  Time: `O(N2)` (`O(N1)` initial fill + `O(N2 - N1)` slides; har step mein `Arrays.equals(freq1, freq2)` constant `26` elements compare karta hai, isliye `O(26 * N2) = O(N2)`) | Space: `O(1)` (`freq1` aur `freq2` dono fixed `26`-sized arrays hain).

### The "Why" Check
1. **Brute Force:**
   `s1` ke sabhi permutations generate karna ya `s2` ke har `n1`-length substring ko sort/compare karna (`O(N1! + N2 * N1 log N1)` ya `O(N2 * N1)`).
2. **Bottleneck:**
   Har substring ko dobara sort ya re-count karne se extra time lagta tha, jabki sliding window mein sirf `1` char add aur `1` char remove hota hai.
3. **Optimization:**
   Fixed-size window (`n1`) ke saath `freq1` aur `freq2` (`26` buckets) maintain karne se `O(N2)` time aur `O(1)` space mein permutation check ho jaata hai (aur `cnt` deficit counter use karke `Arrays.equals` ka `26`-step scan bhi bachaya ja sakta hai).




   ### 1. Logic / Pattern
* **Pattern:** Fixed-Size Sliding Window + Frequency Array
* **Rule:** Do strings permutation tabhi hongi jab unki length aur har character ki frequency same ho.
* **Window Size:** `s1.length()` (Fixed)

### 2. Steps
1. Agar `s1.length() > s2.length()` hai, toh return `false`.
2. `26` size ke 2 arrays (`freq1`, `freq2`) banayein.
3. Pehle loop mein `0` se `n1 - 1` tak dono strings ki frequency fill karein aur `Arrays.equals()` check karein.
4. Agle loop mein `r = n1` se `n2 - 1` tak window slide karein:
   * **Add:** `freq2[s2.charAt(r) - 'a']++` (Naya char)
   * **Remove:** `freq2[s2.charAt(r - n1) - 'a']--` (Purana char)
   * Har step par `Arrays.equals(freq1, freq2)` check karein.
