. Left Rotate Array by D Places

* **Trigger (Pehchan):**
  Array ko `d` steps left (ya right) rotate karna hai
  bina extra space ke (`O(1)` space)
  -> **Reversal Algorithm (3-Step Reverse)**.

* **Core Logic:**
  * Pehle `d = d % n` karein taaki extra rotations hat jayein.
  * Step 1: Pehle `d` elements (`0` se `d-1`) reverse karein.
  * Step 2: Baaki elements (`d` se `n-1`) reverse karein.
  * Step 3: Poore array (`0` se `n-1`) ko reverse kar dein.
  *(Right rotate ke liye: pehle poora array, phir `0..d-1`,
  phir `d..n-1` reverse karein.)*

* **Edge Cases:**
  * `d > n` ho -> `d = d % n` zaroori hai.
  * `d == 0` ya `d` multiple of `n` ho -> array change nahi hoga.
  * `n == 0` (empty array) -> `d % n` par divide-by-zero
    error aayega (`if (n <= 1) return;` safe rehta hai).
  * `d` negative ho (kuch interviews mein) -> `d = (d % n + n) % n`.

* **Complexity:**
  Time: `O(N)` (`O(2N)` swaps) | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   temporary array se,  d to n-1 element ko array me add karnge uske baad 0 to d-1 tak ke 

---
