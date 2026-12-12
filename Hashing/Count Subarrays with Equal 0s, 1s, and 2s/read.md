## Count Subarrays with Equal `0`s, `1`s, and `2`s (Difference-Pair Signature + Prefix Frequency Map)

- **Trigger (Pehchan):**
  Array mein aise contiguous subarrays ginne hon
  jinmein `0`s, `1`s, aur `2`s teeno ki sankhya
  **barabar** ho (`count(0) == count(1) == count(2)`)
  -> **Difference-Pair Signature `(c1 - c0) + "#" + (c2 - c1)`
  + Prefix Frequency Map** (`c0`, `c1`, `c2` prefix
  counts rakhte hue do indices `i` aur `j` ke
  beech equal counts ke liye `c1_j - c1_i == c0_j - c0_i`
  aur `c2_j - c2_i == c1_j - c1_i` hona zaroori
  hai, yani `(c1 - c0)` aur `(c2 - c1)` dono same
  rehne chahiye).

- **Variables:**
  - `ans`: equal `0`s, `1`s, aur `2`s wale subarrays
    ki kul sankhya (`0` se shuru).
  - `c0`, `c1`, `c2`: index `0` se current `ele`
    tak aaye `0`s, `1`s, aur `2`s ki cumulative
    counts (`0` se shuru).
  - `key`: current prefix state ko represent
    karne wali string `(c1 - c0) + "#" + (c2 - c1)`.
  - `map`: `HashMap<String, Integer>` jo pehle
    aaye `key` signatures ki frequency store
    karta hai (`0#0 -> 1` se start hota hai).
  - `ele`: `arr` ke `for-each` loop mein current
    element.

- **Core Logic:**
  - Maano index `l` se `r` tak ke subarray mein
    `0`s, `1`s, aur `2`s equal hain:
    - `c0[r] - c0[l-1] == c1[r] - c1[l-1]`  =>  `c1[r] - c0[r] == c1[l-1] - c0[l-1]`
    - `c1[r] - c1[l-1] == c2[r] - c2[l-1]`  =>  `c2[r] - c1[r] == c2[l-1] - c1[l-1]`
    - Isliye jab bhi `(c1 - c0)` aur `(c2 - c1)`
      ka pair repeat hota hai, toh dono positions
      ke beech `0`s, `1`s, aur `2`s ka badlav
      barabar hota hai.
  - Loop se pehle `key = "0#0"` aur `map.put("0#0", 1)`
    se seed karte hain taaki index `0` se shuru
    hone wale valid subarrays bhi count hon.
  - Har `ele` par `c0++`, `c1++`, ya `c2++` karke
    naya `key = (c1 - c0) + "#" + (c2 - c1)`
    banate hain; `ans += map.getOrDefault(key, 0)`
    se pehle aaye matching prefixes ki sankhya
    `ans` mein jodte hain, aur phir `map.put(key, map.getOrDefault(key, 0) + 1)`
    se `key` ki count badhate hain.
  - Loop khatam hone par `ans` return kar dete
    hain.

- **Edge Cases:**
  - Index `0` se shuru hone wala valid subarray
    ho (jaise `[0, 1, 2]`) -> `c0=1, c1=1, c2=1`
    par `key = "0#0"` banega aur `map.get("0#0")`
    (`1`) `ans` mein jud jaayega.
  - Negative differences `(c1 - c0)` ya `(c2 - c1)`
    aayein (jaise `[0, 0, 1, 2]` mein `c1 - c0 = -1`)
    -> `#` separator ke saath `"-1#1"` jaise keys
    banti hain aur collision avoid hota hai.
  - Kisi bhi ek element (`0`, `1`, ya `2`) ki count
    `0` rahe ya teeno equal na hon -> `ans` `0`
    return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (single pass over `N` elements +
  `O(1)` average `HashMap` lookup/insert; `key`
  string length bounded/constant order ki hoti
  hai) | Space: `O(N)` (`map` mein at most `N + 1`
  distinct state keys store karne ke liye).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` ke liye ending index
   `j >= i` par nested loop chala kar `count0`,
   `count1`, aur `count2` ginna aur teeno equal
   hone par `ans++` karna (`O(N^2)` ya `O(N^3)`).
2. **Bottleneck:**
   Har subarray mein teeno elements ki count
   dobara ginne se `O(N^2)`+ time lagta tha.
3. **Optimization:**
   Teeno counts ke do differences `(c1 - c0)`
   aur `(c2 - c1)` ko `key` mein encode karke
   `HashMap` frequency track karne se single
   `O(N)` pass mein saare valid subarrays count
   ho jaate hain.

---