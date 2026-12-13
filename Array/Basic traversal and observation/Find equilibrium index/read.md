## Equilibrium Index of an Array (Brute Force Left-Sum vs. Right-Sum Scan)

- **Trigger (Pehchan):**
  Array mein aisa index `i` dhoondhna ho jahan
  `i` se pehle ke elements ka sum (`leftSum`)
  aur `i` ke baad ke elements ka sum (`rightSum`)
  barabar ho -> **Index-by-Index Left & Right
  Sum Comparison** (har index `i` ke liye `0` se
  `i - 1` ka sum `leftSum` aur `i + 1` se
  `arr.length - 1` ka sum `rightSum` nikalna;
  `leftSum == rightSum` par `i` return karna,
  aur na milne par `-1` return karna; note: ise
  `totalSum - leftSum - arr[i] == leftSum` se
  `O(N)` prefix/total-sum mein bhi optimize kiya
  ja sakta hai).

- **Variables:**
  - `i`: outer loop index (`0` se `arr.length - 1`)
    jo current candidate equilibrium index ko
    represent karta hai.
  - `leftSum`: index `0` se `i - 1` tak ke elements
    ka sum (har `i` ke liye `0` se reset hota
    hai).
  - `j`: inner loops mein left side (`0` se `i - 1`)
    aur right side (`i + 1` se `arr.length - 1`)
    ke elements ko add karne wala index.
  - `rightSum`: index `i + 1` se `arr.length - 1`
    tak ke elements ka sum (har `i` ke liye `0`
    se reset hota hai).

- **Core Logic:**
  - Outer loop `i = 0` se `arr.length - 1` tak
    chalta hai.
  - Pehle inner loop (`j = 0` se `i - 1`) se
    `leftSum` nikaalte hain (`i == 0` par loop
    nahi chalta, toh `leftSum = 0`).
  - Doosre inner loop (`j = i + 1` se `arr.length - 1`)
    se `rightSum` nikaalte hain (`i == arr.length - 1`
    par loop nahi chalta, toh `rightSum = 0`).
  - Agar `leftSum == rightSum` ho, toh pehla valid
    equilibrium index `i` return kar dete hain.
  - Poore array mein koi equilibrium index na
    mile toh `-1` return hota hai.

- **Edge Cases:**
  - Index `0` equilibrium ho (jaise `[0, -3, 3]`)
    -> `i = 0` par `leftSum = 0` aur `rightSum = 0`
    hoga aur `0` return hoga.
  - Last index `arr.length - 1` equilibrium ho
    (jaise `[5, -5, 10]`) -> `i = 2` par `leftSum = 0`
    aur `rightSum = 0` hoga aur `2` return hoga.
  - Negative numbers ya `0`s array mein hon ->
    sum subtraction/addition se ye approach
    negative values ko bhi handle karti hai.
  - Koi equilibrium index na ho -> `-1` return
    hoga.

- **Time & Space Complexity:**
  Time: `O(N^2)` (har `i` ke liye `leftSum` aur
  `rightSum` nikalne mein lagbhag `N` additions
  lagte hain; `totalSum` formula se ise `O(N)`
  mein kiya ja sakta hai) | Space: `O(1)` (sirf
  `i`, `j`, `leftSum`, `rightSum` variables use
  ho rahe hain, koi extra array/map nahi).

### The "Why" Check
1. **Brute Force:**
   Har index `i` ke liye left (`0..i-1`) aur
   right (`i+1..n-1`) ke elements ko alag-alag
   loops se add karke `leftSum == rightSum` check
   karna (`O(N^2)`).
2. **Bottleneck:**
   Har index `i` par left aur right sums ko
   shuru se dobara jodne se `O(N^2)` time lagta
   hai.
3. **Optimization:**
   Agar poore array ka `totalSum` pehle nikal
   lein, toh har `i` par `rightSum = totalSum - leftSum - arr[i]`
   se `O(1)` mein right sum mil jaata hai aur
   `leftSum += arr[i]` ke saath poora kaam
   `O(N)` time aur `O(1)` space mein ho jaata
   hai.
