## Longest Substring Without Repeating Characters (Variable-Size Sliding Window + Boolean Presence Array)

- **Trigger (Pehchan):**
  Lowercase English letters (`'a'`–`'z'`) waali string `s` mein aise contiguous substring ki **maximum length** (`res`) nikaalni ho jisme **koi bhi character repeat na ho** (all unique characters) -> **Variable-Size Sliding Window (`i` left, `j` right) + `boolean[26]` Presence Array** (agar `s.charAt(j)` abhi window mein `false` hai toh `true` mark karke `res = Math.max(res, j - i + 1)` update aur `j++` karna; duplicate milne par `s.charAt(i)` ko `false` mark karke `i++` se left window shrink karna).

- **Variables:**
  - `check`: `boolean[26]` array jo batata hai ki `'a'` (`index 0`) se `'z'` (`index 25`) tak ka kaunsa character abhi current window `[i .. j - 1]` mein maujood hai (`true`) ya nahi (`false`).
  - `n`: input string `s` ki length (`s.length()`).
  - `i`: sliding window ka left/start pointer (`0` se shuru; duplicate character aane par window shrink karne ke liye aage badhta hai).
  - `j`: sliding window ka right/end pointer (`0` se `n - 1` tak window expand karne ke liye aage badhta hai).
  - `res`: abhi tak milne wale repeating-character-free substring ki maximum length (`0` se shuru).
  - `ch`: `s.charAt(j)` par maujood current right character.
  - `c`: `s.charAt(i)` par maujood left character jise window se bahar nikaala jaata hai.

- **Core Logic:**
  - `boolean[] check = new boolean[26]` aur `i = 0, j = 0, res = 0` se shuru karke `while (j < n)` loop chalate hain.
  - Har step mein `char ch = s.charAt(j)` nikaalte hain:
    - Agar `!check[ch - 'a']` ho (matlab `ch` current window mein pehle se nahi hai), toh `check[ch - 'a'] = true` mark karte hain, `res = Math.max(res, j - i + 1)` se current unique window ki length update karte hain, aur `j++` badhate hain.
    - Agar `check[ch - 'a']` pehle se `true` ho (matlab duplicate character mil gaya), toh `ch` ko `j` par add karne ke bajay left end se shrink karte hain: `char c = s.charAt(i)`, `check[c - 'a'] = false`, aur `i++` karte hain—jab tak wo duplicate character window se nikal na jaaye (`j` tab tak `i` ke piche rukta hai).
  - Loop khatam hone par `res` return kar dete hain.

- **Edge Cases:**
  - Empty string `""` ho -> loop nahi chalega aur `0` return hoga.
  - Saare characters same hon (jaise `"aaaa"`) -> pehle `j = 0` par `res = 1`, uske baad har step par duplicate aane se `i` aur `j` aage badhenge aur `res = 1` hi rahega.
  - Saare characters unique hon (jaise `"abcdef"`) -> `else` kabhi nahi chalega, har step par `res` badhkar `n` (`6`) ho jaayega.
  - Note: Ye code lowercase `'a'`–`'z'` ke liye `boolean[26]` use karta hai; uppercase, digits, ya ASCII/Unicode characters ke liye `boolean[128]`/`boolean[256]` ya `HashSet`/`HashMap` (last index jump) use karna chahiye.

- **Time & Space Complexity:**
  Time: `O(N)` (`j` `0` se `n - 1` tak `N` baar aage badhta hai aur `i` bhi poore string mein maximum `N` baar aage badhta hai; har character at most once set aur at most once unset hota hai) | Space: `O(1)` (`check` ka size fixed `26` booleans hai aur baaki variables constant hain).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` (`0` se `n - 1`) aur ending index `j` (`i` se `n - 1`) ke liye substring ke saare characters check karna ki koi repeat toh nahi ho raha (`O(N^3)` ya `O(N^2)` with a fresh set per start).
2. **Bottleneck:**
   Har naye starting index ya substring ke liye characters ko dobara scan karne se `O(N^2)` / `O(N^3)` time lagta tha, jabki window ke andar duplicate hatane ke liye sirf left pointer `i` ko aage badhana kaafi hota hai.
3. **Optimization:**
   Variable-size sliding window (`i`, `j`) ke saath `boolean[26]` presence array use karne se `O(N)` time aur `O(1)` space mein longest unique-character substring ki length mil jaati hai.



## For String containing English letters, digits, symbols and spaces.
    - use array of 128 or 256 size and don't use ( - 'a'), isse sare character check ho jayenge