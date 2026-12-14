## 3Sum — Unique Triplets Summing to Zero (Sort + Outer Fix + Two Pointers + Duplicate Skipping)

- **Trigger (Pehchan):**
  Array (`nums`) mein aise sabhi **unique triplets**
  `[nums[i], nums[j], nums[k]]` (`i`, `j`, `k`
  distinct indices) nikaalne hon jinka sum **`0`**
  ho, aur output list mein koi duplicate triplet
  repeat na ho -> **Sort Array + Fix `i` + Two
  Pointers (`j`, `k`) + Skip Duplicates at `i`, `j`,
  and `k`** (`Arrays.sort(nums)` ke baad `0` se
  `n - 3` tak `nums[i]` fix karke `sum < 0` par
  `j++`, `sum > 0` par `k--`, aur `sum == 0` par
  `List.of(...)` add karke `j++`, `k--` aur dono
  sides ke duplicate values skip karna).

- **Variables:**
  - `n`: input array `nums` ki length
    (`nums.length`).
  - `ans`: `List<List<Integer>>` jisme saare
    unique zero-sum triplets store hote hain.
  - `i`: outer loop index (`0` se `n - 3`) jo
    triplet ke pehle element `nums[i]` ko fix
    karta hai.
  - `j`: left two-pointer (`i + 1` se start hota
    hai, `sum` badhane ke liye aage badhta hai).
  - `k`: right two-pointer (`n - 1` se start hota
    hai, `sum` ghatane ke liye peeche aata hai).
  - `sum`: current triplet `nums[i] + nums[j] + nums[k]`
    ka yog.
  - `temp`: matched unique triplet `(nums[i], nums[j], nums[k])`
    ki immutable list (`List.of(...)`) jo `ans`
    mein add hoti hai.

- **Core Logic:**
  - Pehle `Arrays.sort(nums)` se array ko sort
    karte hain taaki duplicate values aas-paas aa
    jaayein aur two pointers se `sum` ko `0` ke
    qareeb laaya ja sake.
  - Outer loop `i = 0` se `n - 3` (`i < n - 2`)
    tak chalta hai:
    - Agar `i > 0 && nums[i] == nums[i - 1]` ho,
      toh `continue` karke same `nums[i]` se
      duplicate triplets banne se rokte hain.
  - Har `i` ke liye `j = i + 1` aur `k = n - 1`
    rakhte hain aur `while (j < k)` chalate hain:
    - Agar `sum < 0` ho toh `j++`; agar `sum > 0`
      ho toh `k--`.
    - Agar `sum == 0` ho, toh `List.of(nums[i], nums[j], nums[k])`
      ko `ans` mein add karte hain, phir `j++` aur
      `k--` karke agle index par jaate hain.
    - Iske baad `while (j < k && nums[j] == nums[j - 1]) j++`
      aur `while (j < k && nums[k] == nums[k + 1]) k--`
      se `j` aur `k` ki duplicate values skip
      karte hain (kyunki `nums[i]` aur ek element
      fix hone par teesra element uniquely
      determined hota hai).
  - Loop khatam hone par `ans` return kar dete
    hain.

- **Edge Cases:**
  - Multiple zeros ya duplicates hon (jaise
    `[-1, 0, 1, 2, -1, -4]` ya `[0, 0, 0, 0]`)
    -> `i`, `j`, aur `k` ke duplicate-skipping
    checks se `[0, 0, 0]` ya `[-1, -1, 2]` sirf
    ek hi baar `ans` mein aata hai.
  - Array length `n < 3` ho -> loop nahi chalega
    aur empty list `[]` return hogi.
  - Koi zero-sum triplet na ho -> empty list
    `[]` return hogi.

- **Time & Space Complexity:**
  Time: `O(N^2)` (`Arrays.sort` mein `O(N log N)`
  + outer loop `O(N)` ke andar inner two-pointer
  scan `O(N)`, overall `O(N^2)`) | Space: `O(1)`
  auxiliary space excluding output `ans` (and
  `O(log N)` sort stack in Java `Arrays.sort(int[])`;
  output list `ans` mein `O(K)` unique triplets
  store hote hain).

### The "Why" Check
1. **Brute Force:**
   Teeno indices `i`, `j`, `k` (`0 <= i < j < k < n`)
   par three nested loops chala kar `nums[i] + nums[j] + nums[k] == 0`
   check karna aur duplicate triplets hatane ke
   liye result ko `Set` mein daalna (`O(N^3)`).
2. **Bottleneck:**
   Three nested loops se `O(N^3)` time lagta
   tha, aur sorting/duplicate-skipping ke bina
   duplicate triplets ko filter karne ki extra
   mehnat padti thi.
3. **Optimization:**
   Array sort karke har unique `nums[i]` ke liye
   `j` aur `k` two pointers chalane aur match
   milne par `j` aur `k` ke duplicates skip
   karne se `O(N^2)` time mein bina `Set` ke
   saare unique triplets mil jaate hain.