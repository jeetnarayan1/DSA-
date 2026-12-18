## Fruit Into Baskets — Longest Subarray With At Most 2 Distinct Types (Variable-Size Sliding Window + Frequency Map)

- **Trigger (Pehchan):**
  Array (`fruits`) mein aise contiguous subarray ki **maximum length** (`maxLen`) nikaalni ho jisme **zyada se zyada 2 distinct elements** (`<= 2` types, jaise LeetCode 904: *Fruit Into Baskets*) hon -> **Variable-Size Sliding Window (`l`, `r`) + Frequency `HashMap` (`map.size() <= 2`)** (`map` mein `fruits[r]` add karna; agar `map.size() > 2` ho toh `fruits[l]` ka count `1` ghatana, `0` hone par remove karna, aur `l++` karna; `map.size() <= 2` par `maxLen = Math.max(maxLen, r - l + 1)` update karna).

- **Variables:**
  - `n`: input array `fruits` ki length (`fruits.length`).
  - `l`: sliding window ka left/start pointer (`0` se shuru; distinct fruit types `2` se zyada hone par window shrink karne ke liye aage badhta hai).
  - `r`: sliding window ka right/end pointer (`0` se `n - 1` tak window expand karne ke liye aage badhta hai).
  - `maxLen`: abhi tak milne wale valid (`<= 2` distinct types) subarray ki maximum length (`0` se shuru).
  - `map`: `Map<Integer, Integer>` (`HashMap`) jo current window `[l .. r]` ke har fruit type ki frequency store karta hai; `map.size()` se distinct fruit types ki count milti hai.

- **Core Logic:**
  - Agar `n == 1` ho, toh `return 1`.
  - `l = 0, r = 0, maxLen = 0`, aur `HashMap` initialize karke `while (r < n)` loop chalate hain.
  - Har step mein `fruits[r]` ko `map` mein add karte hain (`map.put(fruits[r], map.getOrDefault(fruits[r], 0) + 1)`).
  - Agar `map.size() > 2` ho, toh left end se ek element ki frequency ghatate hain (`fruits[l]`), `0` hone par `map.remove(fruits[l])` karte hain, aur `l++` badhate hain (note: yahan `if` ke bajay `while (map.size() > 2)` use karna zyada safe hota hai agar kabhi `map.size()` `2` se zyada reh jaaye, halanki single-step expansion mein usually ek `if` kaafi hota hai).
  - Agar `map.size() <= 2` ho, toh `maxLen = Math.max(maxLen, r - l + 1)` se maximum length update karte hain, aur `r++` badhate hain.
  - Loop khatam hone par `maxLen` return kar dete hain.

- **Edge Cases:**
  - `n == 1` ho -> turant `1` return hota hai.
  - Sirf `1` ya `2` distinct fruit types poore array mein hon -> `map.size() > 2` kabhi true nahi hoga aur `maxLen = n` return hoga.
  - Alternating ya clustered duplicates hon (jaise `[1, 2, 1, 2, 3]`) -> `3` aate hi `1` ka count ghatta hai, window shift hoti hai, aur `[2, 1, 2, 3]` / `[1, 2, 1, 2]` mein se max length (`4`) milti hai.

- **Time & Space Complexity:**
  Time: `O(N)` (`r` `0` se `n - 1` tak `N` baar chalta hai aur `l` bhi maximum `N` baar aage badhta hai; har `HashMap` operation average `O(1)` hai) | Space: `O(1)` (`map` mein ek waqt par maximum `3` distinct keys—`2` valid + `1` overflow before removal—hi rehti hain).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` (`0` se `n - 1`) se shuru karke end tak `HashSet` mein fruit types daalna aur `set.size() <= 2` hone par `j - i + 1` ka maximum lena (`O(N^2)`).
2. **Bottleneck:**
   Har naye start index ke liye subarrays dobara scan karne se `O(N^2)` time lagta tha.
3. **Optimization:**
   Variable-size sliding window (`l`, `r`) ke saath frequency `HashMap` rakhne se `O(N)` time aur `O(1)` space mein longest at-most-2-distinct subarray mil jaata hai.