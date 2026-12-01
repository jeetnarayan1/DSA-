## 12. Missing Number in Array (1 to N)

* **Trigger (Pehchan):**
  `1` se `N` tak ke distinct numbers mein se ek number
  missing hai -> **Math Formula (Sum of N)** ya **XOR**.

* **Core Logic:**
  * `n = arr.length + 1` lein aur `1` se `n` tak ka
    expected sum `n * (n + 1) / 2` nikaalein.
  * Loop chalakar array ke saare elements ka actual
    `sum` calculate karein.
  * `expectedSum - actualSum` hi missing number hoga.

* **Edge Cases:**
  * **Integer Overflow:** `n` bada hone par `n * (n + 1)`
    `int` limit cross kar sakta hai, isliye `long` use
    karein (ya XOR approach).
  * Missing number `1` ho ya `N` (last element) ho ->
    formula dono cleanly handle kar leta hai.
  * Sirf 1 element ho (jaise `[2]` -> `1` missing).

* **Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   `1` se `N` tak har number ke liye array mein linear
   search karein (`Time: O(N^2)`).
   *(Better: HashSet / boolean array -> `O(N)` time,
   `O(N)` space.)*
2. **Bottleneck:**
   Linear search mein time zyada lag raha tha, aur
   Hashing mein extra `O(N)` memory waste ho rahi thi.
3. **Optimization:**
   Sum formula use karke single pass (`O(N)`) aur
   `O(1)` space mein missing number nikaal liya.

---
