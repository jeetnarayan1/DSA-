## Smallest Subarray with Sum Greater Than X

- **Trigger (Pehchan):**
  Given target `x` se bada sum wale sabse chhote
  contiguous subarray ki length nikalni ho ->
  **Variable-Size Sliding Window** (two pointers
  `i` aur `j` se window expand aur shrink karna).

- **Core Logic:**
  - Right pointer `j` (`0` se `n - 1`) window ko expand
    karta hai aur `sum` mein `arr[j]` add karta hai.
  - Jab `sum > x` ho jaye, tab inner `while` loop se
    current valid window ki length `j - i + 1` se
    `ans` ko minimize karte hain, phir `arr[i]` ghata
    kar left pointer `i++` se window shrink karte hain
    taaki aur chhota valid window mil sake.
  - Loop khatam hone ke baad agar `ans` abhi bhi
    `Integer.MAX_VALUE` hai toh `0` return karte hain,
    warna `ans`.

- **Edge Cases:**
  - Koi bhi subarray ka sum `x` se bada na ho ->
    `ans` `Integer.MAX_VALUE` hi rahega aur `0` return
    hoga.
  - Single element `arr[j] > x` ho -> `while` loop
    turant chalega, `ans` `1` hoga, aur `i` `j + 1`
    tak aage badh jayega.
  - Negative numbers hon -> `sum` ghataane par `sum`
    badh bhi sakta hai, isliye standard sliding window
    shrink invariant sirf non-negative elements par
    guaranteed sahi kaam karta hai.

- **Complexity:**
  Time: `O(N)` (`j` aur `i` dono `0` se `n - 1` tak
  maximum ek-ek baar aage badhte hain) | Space: `O(1)`
  (sirf `ans`, `sum`, `i`, aur `j` variables use hue
  hain)

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` aur ending index `j` ke
   liye loop chala kar sum `> x` check karna aur
   minimum length nikalna (`O(N^2)` ya `O(N^3)`).
2. **Bottleneck:**
   Har naye `i` ke liye window zero/starting point
   se dobara scan ho rahi thi, halanki ek baar `sum`
   `x` se bada ho jane ke baad aage `j` badhane par
   length aur lambi hi hogi—sirf `i` aage badha kar
   chhota window dhoondhna tha.
3. **Optimization:**
   Two-pointer **Sliding Window** (`i` aur `j`) se
   har element ko maximum do baar (`j` se add aur `i`
   se remove) process karke `O(N^2)` ko `O(N)` kar
   diya.

---