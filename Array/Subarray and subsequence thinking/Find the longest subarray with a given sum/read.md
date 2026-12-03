## Longest Subarray with Sum K

- **Trigger (Pehchan):**
  Target sum `k` ke barabar wale sabse lambe
  contiguous subarray ki length nikalni ho ->
  **Running Subarray Sum (`currSum`)** (positives ke
  liye **Sliding Window**, aur general/negatives ke
  liye **Prefix Sum + HashMap**).

- **Core Logic:**
  - Outer loop `i` (`0` se `n - 1`) subarray ka start
    index fix karta hai aur `currSum = 0` se begin karta
    hai.
  - Inner loop `j` (`i` se `n - 1`) `currSum` mein
    `arr[j]` add karta hai taaki `i..j` ka sum ban sake.
  - Jab `currSum == k` ho, subarray ki length
    `j - i + 1` nikal kar `maxLength` ko
    `Math.max(length, maxLength)` se update karte hain.

- **Edge Cases:**
  - Koi bhi subarray sum `k` ke barabar na ho ->
    `maxLength` `0` hi rahega aur `0` return hoga.
  - Negative numbers ya zeros hon -> `currSum` aage
    badhne par ghat bhi sakta hai, isliye pehle `k`
    milne ke baad bhi aage `j` badhane par aur lamba
    valid subarray mil sakta hai.
  - Array empty ho (`n == 0`) -> loop nahi chalega, `0`
    return hoga.

- **Complexity:**
  Time: `O(N^2)` (nested loops `i` aur `j`) | Space:
  `O(1)` (sirf `currSum`, `length`, aur `maxLength`
  variables use hue hain)

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` pair ke liye `k` loop chala kar
   `i` se `j` tak ka sum nikalna (`O(N^3)`).
2. **Bottleneck:**
   Har naye `j` ke liye `i` se `j` tak dobara sum
   calculate karna pad raha tha, aur `O(N^2)` mein bhi
   purane prefix sums ka reuse nahi ho raha.
3. **Optimization:**
   Yahan `j` loop ke saath `currSum` add karke `k` loop
   hata diya (`O(N^2)`); aage **Prefix Sum + HashMap**
   se first occurrence index store karke `O(N)` mein
   longest length nikal sakte hain (aur sirf non-negative
   numbers hon toh **Sliding Window** se `O(1)` space
   mein `O(N)` mil sakta hai).

---