## Sort Array By Parity (In-Place Swap Two-Pointer Approach for Even First)

- **Trigger (Pehchan):**
  Array (`nums`) ke saare **even** numbers ko
  pehle (`front`) aur **odd** numbers ko baad
  mein (`back`) group karna ho (`in-place` ya
  parity partition) -> **In-Place Swap + Even
  Write Pointer (`pointer`)** (`pointer` ko `0`
  se shuru karke har `nums[i] % 2 == 0` par
  `nums[i]` aur `nums[pointer]` ko swap karna
  aur `pointer++` karna).

- **Variables:**
  - `pointer`: next even element ko rakhne ki
    target index (`0` se start hota hai; `0` se
    `pointer - 1` tak even elements placed
    rehte hain).
  - `n`: input array `nums` ki length
    (`nums.length`).
  - `i`: `0` se `n - 1` tak array scan karne wala
    index.
  - `temp`: `nums[i]` aur `nums[pointer]` ki
    values swap karne ke liye temporary integer
    variable.

- **Core Logic:**
  - `pointer = 0` set karte hain jo us position
    ko point karta hai jahan agla even number
    aana chahiye.
  - `for (int i = 0; i < n; i++)` loop mein jab
    bhi `nums[i] % 2 == 0` (even number) milta
    hai:
    - `nums[i]` aur `nums[pointer]` ko `temp` ke
      through swap karte hain.
    - `pointer++` karte hain taaki agla even
      number uske agle index par aaye.
  - Jab `nums[i]` odd hota hai (`nums[i] % 2 != 0`),
    toh `pointer` wahi ruka rehta hai; isliye
    jab baad mein koi even `nums[i]` aata hai,
    toh swap hone par odd element aage shift ho
    jaata hai aur even element `pointer` par aa
    jaata hai.
  - Loop khatam hone par `nums` return kar dete
    hain (saare even numbers pehle aur odd
    numbers baad mein aa jaate hain).

- **Edge Cases:**
  - Saare numbers even hon -> har step par
    self-swap hoga, `pointer` aage badhta rahega,
    aur array wahi rahega.
  - Saare numbers odd hon -> `nums[i] % 2 == 0`
    kabhi true nahi hoga, koi swap nahi hoga,
    aur array wahi rahega.
  - Negative even/odd numbers ya `0` array mein
    hon -> `0 % 2 == 0` even maana jaata hai,
    aur negative numbers ke saath bhi `% 2 == 0`
    even aur `!= 0` odd ko sahi pehchanta hai.

- **Time & Space Complexity:**
  Time: `O(N)` (single pass over `N` elements
  with `O(1)` swap per even element) | Space:
  `O(1)` (in-place modification, sirf `pointer`,
  `n`, `i`, `temp` variables use hote hain).

### The "Why" Check
1. **Brute Force / Extra Array:**
   Ek naya array ya do lists banakar pehle even
   elements aur phir odd elements daalna (`O(N)`
   time, par `O(N)` extra space).
2. **Bottleneck:**
   Extra array/lists banane se `O(N)` space
   lagti thi, jabki parity partition ke liye
   additional memory ki zaroorat nahi hoti.
3. **Optimization:**
   `pointer` write index ke saath `nums[i] % 2 == 0`
   par in-place swap karne se `O(N)` time aur
   `O(1)` extra space mein array parity ke
   hisab se rearrange ho jaata hai.