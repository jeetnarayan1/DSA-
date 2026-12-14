## 3Sum Closest — Triplet Sum Closest to Target (Sort + Outer Fix + Two Pointers + Closest Tracking)

- **Trigger (Pehchan):**
  Array (`arr`) mein aise teen elements (`triplet`)
  dhoondhne hon jinka sum (`sum`) diye gaye
  `target` ke **sabse qareeb (closest)** ho, aur
  agar do sums ki distance (`diff`) barabar ho
  toh **bada sum (`maxSum`)** return karna ho ->
  **Sort Array + Fix `i` + Two Pointers (`j`,
  `k`) + Track `minDiff` & `maxSum`** (`Arrays.sort(arr)`
  ke baad `0` se `n - 3` tak `arr[i]` fix karke
  `diff = Math.abs(target - sum)` se `minDiff`
  aur `maxSum` update karna, `sum < target` par
  `j++`, `sum > target` par `k--`, aur `sum == target`
  milte hi turant `target` return karna).

- **Variables:**
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `maxSum`: abhi tak mila sabse closest triplet
    sum (`Integer.MIN_VALUE` se start hota hai;
    tie hone par larger `sum` rakhta hai).
  - `minDiff`: `target` aur `maxSum` ke beech ki
    abhi tak ki minimum absolute difference
    (`Integer.MAX_VALUE` se start hota hai).
  - `i`: outer loop index (`0` se `n - 3`) jo
    triplet ke pehle element `arr[i]` ko fix
    karta hai.
  - `j`: left pointer (`i + 1` se start hota hai,
    `sum` badhane ke liye aage badhta hai).
  - `k`: right pointer (`n - 1` se start hota
    hai, `sum` ghatane ke liye peeche aata hai).
  - `sum`: current triplet `arr[i] + arr[j] + arr[k]`
    ka yog.
  - `diff`: current `sum` aur `target` ke beech
    ki absolute doori `Math.abs(target - sum)`.

- **Core Logic:**
  - Pehle `Arrays.sort(arr)` se array ko ascending
    order mein sort karte hain taaki `sum < target`
    par `j++` karne se sum badhe aur `sum > target`
    par `k--` karne se sum ghate.
  - Outer loop `i = 0` se `n - 3` (`i < n - 2`)
    tak chalta hai aur `arr[i]` ko fix karta hai.
  - Har `i` ke liye `j = i + 1` aur `k = n - 1`
    set karke `while (j < k)` chalate hain:
    - `sum = arr[i] + arr[j] + arr[k]` aur
      `diff = Math.abs(target - sum)` nikaalte
      hain.
    - Agar `diff < minDiff` ho, toh naya closest
      sum mila hai—`minDiff = diff` aur `maxSum = sum`
      update karte hain.
    - Agar `diff == minDiff` ho (tie case), toh
      `maxSum = Math.max(sum, maxSum)` se dono
      equally-close sums mein se bada sum store
      karte hain.
    - Phir pointer move karte hain: `sum < target`
      par `j++`, `sum > target` par `k--`, aur
      `sum == target` par `diff == 0` (sabse
      closest possible), isliye seedha `return target`
      kar dete hain.
  - Loop khatam hone par `maxSum` return kar dete
    hain.

- **Edge Cases:**
  - Exact `target` sum mil jaaye -> `sum == target`
    par turant `target` return ho jaata hai.
  - Do alag sums `target` se equal distance par
    hon (jaise `target = 5`, candidate sums `4`
    aur `6`, dono ka `diff = 1`) -> `diff == minDiff`
    wali branch `Math.max(6, 4) = 6` chunti hai.
  - Negative numbers ya `target` negative/`0`
    ho -> `Math.abs(target - sum)` distance ko
    sahi naapta hai aur `maxSum = Integer.MIN_VALUE`
    negative sums ke liye bhi safely update hota
    hai.
  - Array length `n < 3` ho -> loop nahi chalega
    aur `Integer.MIN_VALUE` return hoga.

- **Time & Space Complexity:**
  Time: `O(N^2)` (`Arrays.sort` mein `O(N log N)`
  + outer `O(N)` ke andar inner two-pointer `O(N)`,
  overall `O(N^2)`) | Space: `O(1)` auxiliary
  space (`O(log N)` recursion stack in Java
  `Arrays.sort(int[])`).

### The "Why" Check
1. **Brute Force:**
   Teeno indices `i`, `j`, `k` (`0 <= i < j < k < n`)
   par three nested loops chala kar har triplet
   ka `sum` nikalna aur `Math.abs(target - sum)`
   ke basis par best sum track karna (`O(N^3)`).
2. **Bottleneck:**
   Three nested loops se `O(N^3)` time lagta
   tha kyunki sorted order aur `sum < target` /
   `sum > target` direction ka use nahi ho raha
   tha.
3. **Optimization:**
   Array sort karke har fixed `arr[i]` par `j`
   aur `k` two pointers chalane se time `O(N^3)`
   se `O(N^2)` ho jaata hai aur `O(1)` extra
   space mein closest sum mil jaata hai.