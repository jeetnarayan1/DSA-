Right Rotate Array by K Places (Clockwise)

* **Trigger (Pehchan):**
  Array ko `k` steps right (clockwise) rotate karna hai
  bina extra space ke (`O(1)` space)
  -> **Reversal Algorithm (3-Step Reverse)**.

* **Core Logic:**
  * Pehle `k = k % n` karein taaki extra rotations hat jayein.
  * Step 1: Poore array (`0` se `n-1`) ko reverse karein.
  * Step 2: Pehle `k` elements (`0` se `k-1`) reverse karein.
  * Step 3: Baaki elements (`k` se `n-1`) reverse kar dein.
  *(Note: Left rotate ka exact ulta order hai — yahan poora
  array pehle reverse hota hai.)*

* **Edge Cases:**
  * `k > n` ho -> `k = k % n` zaroori hai.
  * `k == 0` ya `k` multiple of `n` ho -> array same rahega.
  * `n == 0` (empty array) -> `k % n` par divide-by-zero
    error aayega (`if (n <= 1) return;` safe rehta hai).

* **Complexity:**
  Time: `O(N)` (`O(2N)` swaps) | Space: `O(1)`



---
