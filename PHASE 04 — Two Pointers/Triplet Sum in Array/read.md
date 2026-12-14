## Triplet Sum in Array (Sort + Outer Fix + Two Pointers for Target Sum)

- **Trigger (Pehchan):**
  Array mein aise teen elements (`triplet`) ka
  existence check karna ho jinka sum diye gaye
  `target` ke barabar ho (`arr[i] + arr[j] + arr[k] == target`)
  -> **Sort Array + Fix First Element (`i`) + Two
  Pointers (`j` left se, `k` right se)** (`Arrays.sort(arr)`
  ke baad `0` se `n - 3` tak `arr[i]` fix karke
  `j = i + 1`, `k = n - 1` par `sum < target` par
  `j++`, `sum > target` par `k--`, aur `sum == target`
  par `true` return karna).

- **Variables:**
  - `arr`: input integer array jisme triplet
    dhoondhna hai (`Arrays.sort(arr)` se in-place
    sort hota hai).
  - `target`: required triplet sum value.
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `i`: outer loop index (`0` se `n - 3`) jo
    triplet ke pehle element `arr[i]` ko fix
    karta hai.
  - `j`: left pointer (`i + 1` se start hota hai,
    `sum` badhane ke liye aage badhta hai).
  - `k`: right pointer (`n - 1` se start hota
    hai, `sum` ghatane ke liye peeche aata hai).
  - `sum`: current triplet `arr[i] + arr[j] + arr[k]`
    ka yog.

- **Core Logic:**
  - Pehle `Arrays.sort(arr)` se array ko ascending
    order mein sort karte hain taaki two pointers
    se `sum` ko `target` ki taraf move kiya ja
    sake.
  - Outer loop `i = 0` se `n - 3` (`i < n - 2`)
    tak chalta hai aur `arr[i]` ko fix karta hai.
  - Har `i` ke liye `j = i + 1` aur `k = n - 1`
    set karke `while (j < k)` loop chalate hain:
    - `sum = arr[i] + arr[j] + arr[k]` nikaalte
      hain.
    - Agar `sum == target` ho, toh required sum
      wala triplet mil gaya—turant `return true`
      kar dete hain.
    - Agar `sum < target` ho, toh `sum` badhane ke
      liye `j++` karte hain.
    - Agar `sum > target` ho, toh `sum` ghatane ke
      liye `k--` karte hain.
  - Saare `i` aur `(j, k)` pairs check karne ke
    baad bhi koi matching triplet na mile toh
    `return false` karte hain.

- **Edge Cases:**
  - `n < 3` ho -> `i < n - 2` false rahega aur
    `false` return hoga.
  - Negative numbers, `0`, ya duplicate elements
    array mein hon -> sorted two-pointer logic
    unhe handle karta hai.
  - Koi triplet `target` sum nahi banata ->
    `false` return hoga.

- **Time & Space Complexity:**
  Time: `O(N^2)` (`Arrays.sort` mein `O(N log N)`
  + outer `O(N)` ke andar inner two-pointer `O(N)`,
  overall `O(N^2)`) | Space: `O(1)` auxiliary
  space (`O(log N)` recursion stack in Java
  `Arrays.sort(int[])`).

### The "Why" Check
1. **Brute Force:**
   Teeno indices `i`, `j`, `k` (`0 <= i < j < k < n`)
   par three nested loops chala kar `arr[i] + arr[j] + arr[k] == target`
   check karna (`O(N^3)`).
2. **Bottleneck:**
   Three nested loops se `O(N^3)` time lagta
   tha, jabki unsorted `HashSet` approach mein
   har `i` ke liye naya set banane se `O(N)`
   extra space lagti thi.
3. **Optimization:**
   Array sort karke har fixed `arr[i]` par `j`
   aur `k` two pointers chalane se time `O(N^2)`
   mein aa jaata hai aur extra `HashSet` space
   bhi nahi lagti.