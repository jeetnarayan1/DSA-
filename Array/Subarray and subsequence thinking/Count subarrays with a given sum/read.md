## Count Subarrays with Given Sum

- **Trigger (Pehchan):**
  Given target `k` ke barabar sum wale contiguous
  subarrays ki count nikalni ho -> **Running Subarray
  Sum (`curSum`)** (aur optimal `O(N)` ke liye
  **Prefix Sum + HashMap**).

- **Core Logic:**
  - Outer loop `i` (`0` se `n - 1`) subarray ka starting
    index fix karta hai aur `curSum = 0` se start karta
    hai.
  - Inner loop `j` (`i` se `n - 1`) elements ko `curSum`
    mein jodta jata hai taaki `i..j` subarray ka sum
    ban sake.
  - Jab bhi `curSum == k` milta hai, `cnt` ko `1` se
    increment kar dete hain.

- **Edge Cases:**
  - Negative numbers aur zeros hon -> `curSum` badh bhi
    sakta hai aur ghat bhi sakta hai, isliye sliding
    window kaam nahi karta aur har `j` check karna padta
    hai.
  - Target `k` zero ho (`k == 0`) -> zero ya opposite
    sign wale elements (`+2, -2`) se banne wale zero-sum
    subarrays bhi count honge.
  - Array empty ho (`n == 0`) -> loop nahi chalega, `0`
    return hoga.

- **Complexity:**
  Time: `O(N^2)` (nested loops `i` aur `j`) | Space:
  `O(1)` (sirf `curSum` aur `cnt` variables use hue
  hain)

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` pair ke liye third loop `k` (`i` se
   `j`) chala kar subarray ka sum nikalna aur `k` se
   compare karna (`O(N^3)`).
2. **Bottleneck:**
   Har naye `j` par `i` se `j` tak ka sum dobara joda
   ja raha tha, aur `O(N^2)` mein bhi har `i` ke liye
   purane prefix sums ka use nahi ho raha.
3. **Optimization:**
   Is code mein `j` ke saath `curSum` update karke `k`
   loop hata diya (`O(N^2)`); optimal version mein
   **Prefix Sum + frequency map** se `curSum - k` kitni
   baar aaya hai ye `O(1)` mein check karke `O(N)` time
   mein count nikal sakte hain.

---