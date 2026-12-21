## Number of Substrings Containing All Three Characters (Last-Seen Index Tracking)

- **Trigger (Pehchan):**
  String `s` (sirf `'a'`, `'b'`, `'c'`) mein aise substrings ki total count nikaalni ho jisme **teeno characters kam se kam ek baar** aayein (LeetCode 1358) -> **Last-Seen Index (`lastA`, `lastB`, `lastC`) + `min + 1` Counting**.

- **Variables:**
  - `lastA`, `lastB`, `lastC`: abhi tak dekhe gaye `'a'`, `'b'`, `'c'` ke latest indices (`-1` se start).
  - `count`: valid substrings ki total count.

- **Core Logic:**
  - **Idea:** Agar index `i` par teeno `'a'`, `'b'`, `'c'` kahin na kahin aa chuke hain, toh sabse pehle jo character "purana" pada hai uska index `minIdx = min(lastA, lastB, lastC)` hai.
  - **Counting Valid Starts:** `0` se lekar `minIdx` tak kisi bhi index `start` se shuru karke `i` par khatam hone wale substring `[start .. i]` mein teeno characters zaroor honge—aise total `minIdx + 1` substrings bante hain.
  - **Update:** Har `i` par `lastA`/`lastB`/`lastC` update karte hain, aur teeno `!= -1` hone par `count += minIdx + 1` jod dete hain.

- **Edge Cases:**
  - Koi bhi character missing ho (jaise `"aaabbb"`) -> `minIdx` condition kabhi true nahi hogi, `0` return hoga.
  - String ki length `< 3` -> valid substring possible nahi, `0` return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` substring check karna ki usme `'a'`, `'b'`, `'c'` teeno hain ya nahi (`O(N^2)` / `O(N^3)`).
2. **Bottleneck:**
   Har substring ko dobara scan karne se aur ek valid end `i` ke baad ke saare extensions ko alag-alag ginne se time waste hota tha.
3. **Optimization:**
   Sirf teeno characters ke latest indices track karke `min(lastA, lastB, lastC) + 1` se `O(N)` time mein saare valid substrings ek saath count ho jaate hain.