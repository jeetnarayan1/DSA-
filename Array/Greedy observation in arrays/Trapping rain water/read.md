## Trapping Rain Water

- **Trigger (Pehchan):**
  Elevation / bar heights ke beech trapped total
  rainwater nikalna ho -> **Prefix Max & Suffix Max
  Arrays** (har index par paani ki height left max
  aur right max ki minimum boundary se decide hoti
  hai).

- **Variables:**
  - `left`: har index `i` ke liye left side (including
    `i`) ki sabse badi bar height store karne wala
    prefix max array.
  - `right`: har index `i` ke liye right side (including
    `i`) ki sabse badi bar height store karne wala
    suffix max array.
  - `result`: sabhi bars par jama total trapped paani
    ki quantity.
  - `minOf2`: current index `i` par `left[i]` aur
    `right[i]` mein se chhoti boundary (paani ka
    maximum level).

- **Core Logic:**
  - `left` array mein `0` se `n - 1` tak running max
    bharte hain aur `right` array mein `n - 1` se `0`
    tak running max bharte hain, taaki har index ke
    dono taraf ki sabse oonchi deewar turant mil
    sake.
- Loop `i` (`1` se `n - 2`) par har position ke liye
    `minOf2 = Math.min(left[i], right[i])` nikalte
    hain—kyunki paani us chhoti deewar se upar nahi
    ruk sakta.
- Us boundary level mein se current bar ki height
    `arr[i]` ghata kar (`minOf2 - arr[i]`) jo bachta
    hai, use `result` mein jod dete hain.

- **Edge Cases:**
  - Bars strictly ascending ya descending hon (jaise
    `[1, 2, 3, 4]` ya `[4, 3, 2, 1]`) -> ek taraf ki
    boundary hamesha current height se badi nahi
    hogi, isliye `result` `0` hi rahega.
  - Array mein `2` se kam bars hon (`n < 3`) ->
    beech mein paani rukne ke liye jagah nahi hoti,
    loop nahi chalega aur `0` return hoga.
  - Flat heights ya zero heights -> `minOf2 - arr[i]`
    `0` ya non-negative value dega, koi negative
    water add nahi hoga.

- **Complexity:**
  Time: `O(N)` (teen linear passes `left`, `right`,
  aur `result` ke liye) | Space: `O(N)` (`left` aur
  `right` arrays ki wajah se)

### The "Why" Check
1. **Brute Force:**
   Har index `i` (`1` se `n - 2`) ke liye left mein
   `0..i` aur right mein `i..n - 1` tak loops chala
   kar max height dhundhna (`O(N^2)`).
2. **Bottleneck:**
   Har index par left aur right max nikalne ke liye
   unhi elements ko baar-baar scan karna pad raha tha.
3. **Optimization:**
   Prefix max (`left`) aur suffix max (`right`) arrays
   pehle se precompute karne se har index par boundary
   `O(1)` mein mil gayi, jisse time `O(N^2)` se `O(N)`
   ho gaya.

---