Equilibrium Index of an Array

* **Trigger (Pehchan):**
  Kisi index ke left side aur right side ka sum barabar
  chahiye (index khud exclude hoga) ->
  **Prefix Sum + Suffix Sum (`total - prefSum - arr[i]`)**.

* **Core Logic:**
  * Pehle poore array ka `total` sum nikaal lein;
    `prefSum = 0` rakhein.
  * Har index `i` par `sufSum = total - prefSum - arr[i]`
    calculate karein.
  * Agar `prefSum == sufSum` ho, toh `i` return kar dein.
  * Warna `prefSum += arr[i]` karke aage badhein.

* **Edge Cases:**
  * Koi equilibrium index na ho -> `-1` return hoga.
  * Index `0` equilibrium ho (`prefSum == 0` aur baaki
    sabka sum `0` ho) -> pehle hi iteration mein handle.
  * Last index (`n - 1`) equilibrium ho (`sufSum == 0`) ->
    `sufSum` `0` aayega aur `prefSum` se match karega.
  * Negative numbers aur `0`s array mein ho sakte hain
    (isliye two-pointer sum comparison yahan kaam nahi
    karta).

* **Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har index `i` ke liye `0..i-1` ka sum aur `i+1..n-1`
   ka sum alag loops se nikaalein (`Time: O(N^2)`).
2. **Bottleneck:**
   Har index par left aur right sums dobara calculate
   karne se repeated addition ho raha tha.
3. **Optimization:**
   `total` sum aur running `prefSum` se `sufSum` ko `O(1)`
   mein nikaal liya (`total - prefSum - arr[i]`), jisse
   bina extra prefix/suffix arrays ke `O(N)` time aur
   `O(1)` space mein kaam ho gaya.

---


Prefix Sum & Suffix Sum (Core Technique)

* **Trigger (Pehchan):**
  Array mein repeated range sum queries (`L` to `R`),
  left/right cumulative totals, ya kisi index ko
  exclude karke left-right sum chahiye
  -> **Prefix Sum / Suffix Sum Array**.

* **Core Logic:**
  * **Prefix Sum (`pref[i]`):** Index `0` se `i` tak ke
    sabhi elements ka sum.
    * `pref[0] = arr[0]`
    * `pref[i] = pref[i - 1] + arr[i]`
    * Range sum `[L..R]`: `pref[R] - (L > 0 ? pref[L - 1] : 0)`
  * **Suffix Sum (`suf[i]`):** Index `i` se `n - 1` tak ke
    sabhi elements ka sum.
    * `suf[n - 1] = arr[n - 1]`
    * `suf[i] = suf[i + 1] + arr[i]`
    * Range sum `[L..R]`: `suf[L] - (R < n - 1 ? suf[R + 1] : 0)`
  * **Space Optimization:** Agar sirf one-pass mein
    left/right sum chahiye, toh pure array ki jagah
    `total` sum aur ek running variable (`prefSum` ya
    `sufSum`) se `O(1)` space mein kaam ho sakta hai.

* **Edge Cases:**
  * `L == 0` ya `R == n - 1` par boundary check
    (`L > 0` / `R < n - 1`) zaroori hai taaki out-of-bounds
    na aaye.
  * Array empty ho (`n == 0`) -> handle karna zaroori hai.
  * Large values / many queries par `long` use karein
    taaki integer overflow na ho.
  * Negative numbers aur zeros par bhi ye technique
    100% kaam karti hai.

* **Complexity:**
  Precomputation: `Time: O(N) | Space: O(N)`
  Per Query: `Time: O(1)` (Running variable: `Space: O(1)`)

### The "Why" Check
1. **Brute Force:**
   Har range `[L..R]` ya index `i` ke liye `L` se `R` tak
   loop chala kar dobara sum nikaalein
   (`Time: O(N)` per query -> `O(Q * N)` for `Q` queries).
2. **Bottleneck:**
   Ek hi subarray ke elements ka sum har query mein
   baar-baar add karna pad raha tha.
3. **Optimization:**
   Ek baar `O(N)` mein cumulative sums store karke
   (ya `total` + running sum use karke) har query ka
   answer `O(1)` time mein nikaal liya.

---
