## Largest Subarray of 0s and 1s

- **Trigger (Pehchan):**
  Binary array (`0`s aur `1`s) mein equal number of
  `0`s aur `1`s wale sabse lambe contiguous subarray
  ki length nikalni ho -> **Equal Count / Balance
  Tracking** (`0` ko `-1` maankar **Prefix Sum +
  HashMap** mein optimize hota hai).

- **Core Logic:**
  - Agar array empty ho (`n == 0`) toh seedha `0` return
    karte hain.
  - Outer loop `i` (`0` se `n - 1`) subarray ka start
    index fix karta hai aur `zeroCount`, `oneCount` ko
    `0` set karta hai.
  - Inner loop `j` (`i` se `n - 1`) `arr[j]` ke hisab
    se `zeroCount` ya `oneCount` badhata hai; jab
    `zeroCount == oneCount` ho, length `j - i + 1` se
    `length` (`maxLength`) update karte hain.

- **Edge Cases:**
  - Array empty ho (`n == 0`) -> shuru mein hi `0`
    return ho jata hai.
  - Saare `0`s ya saare `1`s hon (jaise `[1, 1, 1]`) ->
    `zeroCount == oneCount` kabhi nahi hoga, `0`
    return hoga.
  - Sirf 1 element ho -> equal count possible nahi,
    `0` return hoga.

- **Complexity:**
  Time: `O(N^2)` (do nested loops `i` aur `j`) | Space:
  `O(1)` (sirf count aur length variables use hue
  hain)

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` subarray ke liye `k` loop chala kar
   `0`s aur `1`s count karna (`O(N^3)`).
2. **Bottleneck:**
   Har naye `j` par `i` se `j` tak counts dobara
   calculate ho rahe the, aur `O(N^2)` mein bhi har
   `i` ke liye counts zero se dobara shuru ho rahe
   hain.
3. **Optimization:**
   Is code mein `j` ke saath counts increment karke
   `k` loop hata diya (`O(N^2)`); optimal `O(N)` ke
   liye `0` ko `-1` treat karke **Prefix Sum** banao
   aur `HashMap` mein har balance (`sum`) ka earliest
   index store kar lo.

---