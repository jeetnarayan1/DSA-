## Minimum Window Substring (Variable-Size Sliding Window + ASCII Frequency Array + Deficit Counter)

- **Trigger (Pehchan):**
  String `s` mein aisa **sabse chhota contiguous substring** dhoondhna ho jisme pattern `p` ke **sabhi characters (including duplicates)** maujood hon (jaise LeetCode 76: *Minimum Window Substring*), aur aisa koi window na mile toh `""` return karna ho -> **Variable-Size Sliding Window (`left`, `right`) + `freq[256]` Array + Remaining Needed Counter `count`** (`p` ke chars ka `freq` aur `count = p.length()` set karna; `right` se `freq[rc] > 0` par `count--` aur `freq[rc]--`; jab `count == 0` ho tab `minLen`/`start` update karke `left` se shrink karna aur `freq[lc]++`, `freq[lc] > 0` par `count++` karna).

- **Variables:**
  - `freq`: `int[256]` ASCII frequency difference array; positive value ka matlab hai ki itne characters abhi `s` ki window mein laane baaki hain, aur negative value ka matlab hai ki window mein wo character extra hai.
  - `left`: sliding window ka left/start pointer (`0` se shuru; valid window milne par use shrink karke aur chhota substring dhoondhne ke liye aage badhta hai).
  - `right`: sliding window ka right/end pointer (`0` se `s.length() - 1` tak window expand karne ke liye aage badhta hai).
  - `count`: `p` ke kitne required character slots abhi satisfy hona baaki hain (`p.length()` se shuru; `count == 0` hone ka matlab hai ki current window `[left .. right - 1]` mein `p` ke sabhi characters cover ho chuke hain).
  - `minLen`: abhi tak milne wale valid window ki minimum length (`Integer.MAX_VALUE` se initialized).
  - `start`: best (`minLen`) valid window ka starting index (`0` se shuru).
  - `rc`: `s.charAt(right)` par maujood current incoming character.
  - `lc`: `s.charAt(left)` par maujood current outgoing character.

- **Core Logic:**
  - Agar `s.length() < p.length()` ho, toh turant `""` return karte hain.
  - `p` ke har character ke liye `freq[c]++` karte hain aur `count = p.length()` set karte hain.
  - `while (right < s.length())` loop mein window expand karte hain:
    - `rc = s.charAt(right)` lete hain; agar `freq[rc] > 0` ho (matlab ye character abhi zaroori tha), toh `count--` karte hain.
    - `freq[rc]--` aur `right++` karte hain.
  - Jab `count == 0` ho jaaye (window valid hai), toh `while (count == 0)` se left se shrink karte hain:
    - Agar `right - left < minLen` ho, toh `minLen = right - left` aur `start = left` update karte hain.
    - `lc = s.charAt(left)` ko bahar nikaalne ke liye `freq[lc]++` karte hain; agar `freq[lc] > 0` ho jaaye (matlab koi zaroori character kam pad gaya), toh `count++` karte hain.
    - `left++` badhate hain.
  - Loop ke baad agar `minLen == Integer.MAX_VALUE` ho toh `""`, warna `s.substring(start, start + minLen)` return karte hain.

- **Edge Cases:**
  - `s.length() < p.length()` ya koi valid window na mile (jaise `s = "a"`, `p = "aa"`) -> `""` return hota hai.
  - `p` mein duplicate characters hon (jaise `p = "aab"`) -> `freq[rc] > 0` aur `freq[lc] > 0` checks exact multiplicity enforce karte hain.
  - Uppercase, lowercase, digits, ya symbols hon -> `int[256]` poore extended ASCII range ko cover karta hai.

- **Time & Space Complexity:**
  Time: `O(N + M)` (`M = p.length()`, `N = s.length()`; `right` aur `left` dono `0` se `N` tak maximum ek-ek baar jaate hain, har step `O(1)`) | Space: `O(1)` auxiliary (`freq[256]` fixed size hai; `p.toCharArray()` `O(M)` temporary array banata hai, jise `charAt` se bachaya ja sakta hai).

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` substring nikaal kar check karna ki kya usme `p` ke sabhi characters required count ke saath hain (`O(N^3)` ya `O(N^2 * M)`).
2. **Bottleneck:**
   Har candidate substring ko dobara frequency-check karne se `O(N^2)` / `O(N^3)` time lagta tha.
3. **Optimization:**
   `freq[256]` ke saath single `count` deficit counter rakhne se `count == 0` check `O(1)` mein ho jaata hai aur `left`/`right` pointers ke saath `O(N + M)` time mein minimum window mil jaati hai.