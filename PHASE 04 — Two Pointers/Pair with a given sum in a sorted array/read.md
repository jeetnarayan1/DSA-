## Count Pairs with Given Sum in Sorted Array (Two Pointers + Duplicate Combinatorics)

- **Trigger (Pehchan):**
  Sorted array (`arr`) mein aise pairs `(a, b)`
  ki total sankhya ginni ho jinka sum `target`
  ke barabar ho, aur array mein duplicates bhi
  aa sakte hain -> **Two Pointers (`i` aur `j`) +
  Duplicate Group Counting** (`sum < target` par
  `i++`, `sum > target` par `j--`; `sum == target`
  par `arr[i] == arr[j]` hone par `m*(m-1)/2`
  pairs jodkar `break`, aur alag values hone par
  `left` aur `right` duplicate counts ka
  product `left * right` jodna).

- **Variables:**
  - `n`: sorted array `arr` ki length
    (`arr.length`).
  - `i`: left pointer (`0` se start hota hai).
  - `j`: right pointer (`n - 1` se start hota
    hai).
  - `count`: sum `target` wale total valid pairs
    ki sankhya (`0` se shuru).
  - `sum`: current pair `arr[i] + arr[j]` ka
    yog.
  - `temp`: jab `arr[i] == arr[j]` ho, toh
    `j - i` (`m - 1`, jahan `m = j - i + 1`
    identical elements hain); formula
    `temp * (temp + 1) / 2` = `m * (m - 1) / 2`
    pairs deta hai.
  - `left`, `right`: `arr[i] != arr[j]` hone par
    left side mein `arr[i]` ke identical copies
    ki sankhya aur right side mein `arr[j]` ke
    identical copies ki sankhya.

- **Core Logic:**
  - `while (i < j)` ke andar `sum = arr[i] + arr[j]`
    nikalte hain:
    - `sum < target` ho toh sum badhane ke liye
      `i++` karte hain.
    - `sum > target` ho toh sum ghatane ke liye
      `j--` karte hain.
  - Jab `sum == target` ho:
    - Agar `arr[i] == arr[j]` hai, toh `i` se
      `j` tak saare elements ek hi value ke hain
      (`m = j - i + 1` elements). Unmein se koi
      bhi `2` elements chunne ke total pairs
      `m * (m - 1) / 2` = `(j - i) * (j - i + 1) / 2`
      hotay hain (`temp = j - i`). Iske baad
      beech ke saare elements cover ho jaate hain,
      isliye `break` kar dete hain.
    - Agar `arr[i] != arr[j]` hai, toh `left = 1`
      se shuru karke `arr[i] == arr[i + 1]` tak
      `left++`, `i++` karte hain; waise hi `right = 1`
      se `arr[j] == arr[j - 1]` tak `right++`,
      `j--` karte hain.
    - Har left copy ka har right copy ke saath
      pair ban sakta hai, isliye `count += left * right`
      karte hain aur phir `i++`, `j--` se agle
      distinct values par badhte hain.
  - Loop ke baad `count` return kar dete hain.

- **Edge Cases:**
  - Saare elements same hon aur `2 * x == target`
    (jaise `[2, 2, 2, 2]`, `target = 4`) ->
    `arr[i] == arr[j]` branch chalegi, `m = 4`,
    `temp = 3`, `3 * 4 / 2 = 6` pairs count
    honge aur `break` ho jaayega.
  - Dono ends par multiple duplicates hon
    (jaise `[1, 1, 1, 5, 5]`, `target = 6`) ->
    `left = 3`, `right = 2`, `3 * 2 = 6` pairs
    count honge.
  - Koi pair na mile -> `count` `0` return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (har element ko `i` aur `j`
  pointers ek hi baar cross/advance karte hain)
  | Space: `O(1)` (sirf kuch integer variables
  use ho rahe hain, koi extra data structure
  nahi).

### The "Why" Check
1. **Brute Force:**
   Har pair `(a, b)` (`0 <= a < b < n`) par
   nested loop chala kar `arr[a] + arr[b] == target`
   par `count++` karna (`O(N^2)`).
2. **Bottleneck:**
   Duplicates aane par simple `i++` ya `j--`
   karne se pairs miss ho sakte hain, aur naive
   nested loop se `O(N^2)` time lagta hai.
3. **Optimization:**
   Sorted array par two pointers ke saath
   same-value combinatorics (`m*(m-1)/2`) aur
   cross-value multiplication (`left * right`)
   use karne se `O(N)` time aur `O(1)` space
   mein saare pairs gin jaate hain.