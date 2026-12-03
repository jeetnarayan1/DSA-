## Maximum Subarray Sum

- **Trigger (Pehchan):**
  Contiguous subarray ka maximum sum nikalna ho ->
  **Running Subarray Sum (`currSum`)** (aur further
  optimize karne ke liye **Kadane's Algorithm**).

- **Core Logic:**
  - `maxSum` ko `arr[0]` se initialize karte hain taaki
    negative numbers ke saath bhi sahi answer aaye.
  - Outer loop `i` (`0` se `n - 1`) subarray ka start
    index fix karta hai aur `currSum = 0` reset karta hai.
  - Inner loop `j` (`i` se `n - 1`) elements ko `currSum`
    mein jodta jata hai aur har step par `maxSum` ko
    `Math.max(currSum, maxSum)` se update karta hai.

- **Edge Cases:**
  - Saare elements negative hon (jaise `[-8, -3, -6]`) ->
    `maxSum = arr[0]` se start karne par sabse bada
    (least negative) element `-3` sahi return hoga.
  - Array mein sirf 1 element ho (`[-4]`) -> `-4` return
    hoga.
  - Array empty ho (`n == 0`) -> `arr[0]` par
    `ArrayIndexOutOfBoundsException` aayega (isliye
    non-empty input assumed hota hai).

- **Complexity:**
  Time: `O(N^2)` (do nested loops `i` aur `j`) | Space:
  `O(1)` (sirf `currSum` aur `maxSum` variables use
  hue hain)

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` subarray ke liye `k` loop chala kar
   `i` se `j` tak dubara sum nikalna (`O(N^3)`).
2. **Bottleneck:**
   `j` aage badhne par purana sum dobara calculate ho
   raha tha, aur is current code mein bhi har naye `i`
   ke liye `currSum` zero se dubara start ho raha hai.
3. **Optimization:**
   Is code ne `k` loop hata kar `O(N^3)` ko `O(N^2)`
   kar diya; aage **Kadane's Algorithm** mein negative
   `currSum` ko `0` par reset karke `i` loop bhi hat
   jayega aur time `O(N)` ho jayega.

---