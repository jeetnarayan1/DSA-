## Median of Two Sorted Arrays (Two-Pointer Linear Scan)

- **Trigger (Pehchan):**
  Do sorted arrays (`nums1` aur `nums2`) ke
  combined elements ka median nikalna ho bina
  poore `m + n` elements ka naya merged array
  banaye -> **Two-Pointer Half-Way Merge Scan**
  (`i` aur `j` pointers se sirf `(m + n) / 2`
  steps tak chal kar aakhiri do middle values
  `m1` aur `m2` track karna).

- **Variables:**
  - `m`, `n`: `nums1` aur `nums2` ki lengths.
  - `i`, `j`: `nums1` aur `nums2` ke current
    element pointers (`0` se shuru).
  - `m1`: current step mein chuna gaya latest
    merged element (odd total par yahi median
    hota hai, even par second middle element).
  - `m2`: pichhle step mein chuna gaya element
    (`m1` update hone se pehle `m2 = m1` save
    hota hai; even total par `(m1 + m2) / 2.0`
    ke liye kaam aata hai).
  - `count`: `0` se `(m + n) / 2` tak chalne wala
    step counter.

- **Core Logic:**
  - `count = 0` se `(m + n) / 2` tak har step mein
    `m2 = m1` karke purana `m1` store karte hain.
  - Jab `i != m && j != n` ho, tab `nums1[i]` aur
    `nums2[j]` mein se chhota element utha kar `m1`
    mein daalte hain aur us pointer ko aage badhate
    hain; ek array khatam hone par `else if (i < m)`
    ya `else` se doosre array ke `nums1[i++]` ya
    `nums2[j++]` se `m1` update karte hain.
  - Note on return: loop ke baad median odd length
    (`(m + n) % 2 == 1` ya `(m + n) % 2 != 0`)
    par `m1` (as `double`) aur even length par
    `(m1 + m2) / 2.0` hona chahiye (dhyan dein:
    diya gaya return line `(m + n) / 2 == 1` aur
    `(m + n) / 2.0` length/half-sum ki bug dikhata
    hai, jise `(m + n) % 2 == 1 ? m1 : (m1 + m2) / 2.0`
    se fix kiya jaata hai).

- **Edge Cases:**
  - Ek array empty ho (`m == 0` ya `n == 0`) ->
    `i != m && j != n` false hoga aur non-empty
    array ke `i++` / `j++` se `m1` aur `m2` sahi
    milenge.
  - Total length odd vs. even ho -> `(m + n) % 2`
    check karke odd mein `m1` aur even mein
    `(m1 + m2) / 2.0` return karna zaroori hai.
  - Duplicate ya negative values hon -> `nums1[i] > nums2[j]`
    comparison negative aur equal elements par bhi
    sahi kaam karta hai.

- **Complexity:**
  Time: `O(m + n)` (half-scan `(m + n) / 2 + 1`
  steps mein chalta hai) | Space: `O(1)` (sirf
  `i`, `j`, `m1`, `m2`, `count` variables; extra
  merged array nahi banaya gaya)

### The "Why" Check
1. **Brute Force:**
   Dono arrays ke saare `m + n` elements ko ek
   naye array mein merge/sort karke middle index
   se median nikalna (`O((m + n) log(m + n))` ya
   `O(m + n)` time aur `O(m + n)` space).
2. **Bottleneck:**
   Poora `m + n` array store karne se `O(m + n)`
   space lagti thi, jabki median ke liye aage
   ke aadhe elements ki zaroorat hi nahi hoti.
3. **Optimization:**
   Do pointers (`i`, `j`) aur `m1`/`m2` se sirf
   `(m + n) / 2` steps chalne se extra array
   space `O(1)` ho jaati hai (aur optimal binary
   search partition se isse `O(log(min(m, n)))`
   tak aur fast kiya ja sakta hai).

---