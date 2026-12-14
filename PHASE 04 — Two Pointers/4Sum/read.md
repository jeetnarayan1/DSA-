- **Core Variables:**
  - `n`: input array `arr` ki length (`arr.length`).
  - `st`: `Set<ArrayList<Integer>>` jo sorted quadruplets store karke duplicate `4`-tuples ko automatically deduplicate karta hai.
  - `ans`: final `ArrayList<ArrayList<Integer>>` jisme saare unique `4`-sum quadruplets return karne ke liye collect hote hain.
  - `i`: outer loop index (`0` se `n - 3`) jo quadruplet ke pehle element `arr[i]` ko fix karta hai.
  - `j`: second loop index (`i + 1` se `n - 2`) jo quadruplet ke doosre element `arr[j]` ko fix karta hai.
  - `set`: `HashSet<Integer>` jo current `(i, j)` pair ke liye abhi tak dekhe gaye elements (`arr[j + 1]` se `arr[k - 1]`) ko `O(1)` lookup ke liye store karta hai.
  - `k`: inner loop index (`j + 1` se `n - 1`) jo current teesre element `arr[k]` ko point karta hai.
  - `sum`: teeno fixed/current elements `arr[i] + arr[j] + arr[k]` ka sum.
  - `required`: chauthi required value `target - sum` taaki `arr[i] + arr[j] + arr[k] + required == target` ho.
  - `temp`: matched `4` elements `(arr[i], arr[j], arr[k], required)` ki `ArrayList<Integer>`, jise `Collections.sort(temp)` se sort karke `st` mein daala jaata hai.

- **Core Logic:**
  - Pehle element `arr[i]` (`0` se `n - 3`) aur doosre element `arr[j]` (`i + 1` se `n - 2`) ke do nested loops se pairs fix karte hain, aur har `(i, j)` pair ke liye ek fresh `HashSet<Integer> set` banate hain.
  - Inner loop (`k = j + 1` se `n - 1`) mein `sum = arr[i] + arr[j] + arr[k]` aur `required = target - sum` nikaalte hain.
  - Agar `set.contains(required)` true ho, toh `arr[i]`, `arr[j]`, `arr[k]`, aur `required` ka sum `target` ban raha hai—inhe `temp` list mein daal kar `Collections.sort(temp)` se sort karte hain aur `st.add(temp)` se unique quadruplet set mein add kar dete hain.
  - Phir `set.add(arr[k])` se `arr[k]` ko aage ke `k` steps ke liye `set` mein insert karte hain.
  - Sabhi loops ke baad `st` ke har sorted `temp` quadruplet ko `ans` mein copy karke `return ans` kar dete hain.

  ## 4Sum — Unique Quadruplets Summing to Target (Sort + Two Outer Loops + Two Pointers + Duplicate Skipping)

- **Trigger (Pehchan):**
  Array (`nums`) mein aise sabhi **unique quadruplets**
  `[nums[i], nums[j], nums[k], nums[l]]` (`i`, `j`,
  `k`, `l` distinct indices) nikaalne hon jinka sum
  diye gaye `target` ke barabar ho (`== target`),
  aur output list mein koi duplicate quadruplet
  repeat na ho -> **Sort Array + Fix First Two
  Elements (`i`, `j`) + Two Pointers (`k`, `l`) +
  Skip Duplicates at `i`, `j`, `k`, and `l` + Use
  `long` for Sum** (`Arrays.sort(nums)` ke baad
  `i` aur `j` fix karke `long sum = (long) nums[i] + nums[j] + nums[k] + nums[l]`
  nikalna, `sum < target` par `k++`, `sum > target`
  par `l--`, aur `sum == target` par `List.of(...)`
  add karke `k++`, `l--` aur dono sides ke duplicate
  values skip karna).

- **Variables:**
  - `n`: input array `nums` ki length
    (`nums.length`).
  - `ans`: `List<List<Integer>>` jisme saare
    unique `target`-sum quadruplets store hote
    hain.
  - `i`: outer loop index (`0` se `n - 4`) jo
    quadruplet ke pehle element `nums[i]` ko fix
    karta hai (`j`, `k`, `l` ke liye kam se kam
    teen elements bachne chahiye).
  - `j`: second loop index (`i + 1` se `n - 3`) jo
    quadruplet ke doosre element `nums[j]` ko fix
    karta hai.
  - `k`: left two-pointer (`j + 1` se start hota
    hai, `sum` badhane ke liye aage badhta hai).
  - `l`: right two-pointer (`n - 1` se start hota
    hai, `sum` ghatane ke liye peeche aata hai).
  - `sum`: `long` variable jo `nums[i] + nums[j] + nums[k] + nums[l]`
    ka sum hold karta hai taaki `int` overflow na
    ho.
  - `temp`: matched unique quadruplet `(nums[i], nums[j], nums[k], nums[l])`
    ki immutable list (`List.of(...)`) jo `ans`
    mein add hoti hai.

- **Core Logic:**
  - Pehle `Arrays.sort(nums)` se array ko ascending
    order mein sort karte hain taaki duplicates
    adjacent aa jaayein aur two pointers se `sum`
    ko `target` ke barabar laaya ja sake.
  - Outer loop `i = 0` se `n - 4` (`i < n - 3`)
    tak chalta hai:
    - Agar `i > 0 && nums[i] == nums[i - 1]` ho,
      toh `continue` karke same `nums[i]` se
      duplicate quadruplets banne se rokte hain.
  - Inner loop `j = i + 1` se `n - 3` (`j < n - 2`)
    tak chalta hai:
    - Agar `j > i + 1 && nums[j] == nums[j - 1]`
      ho, toh `continue` karke fixed `nums[i]` ke
      saath same `nums[j]` se duplicate
      quadruplets banne se rokte hain.
  - Har `(i, j)` pair ke liye `k = j + 1` aur
    `l = n - 1` set karke `while (k < l)` loop
    chalate hain:
    - `long sum = (long) nums[i] + nums[j] + nums[k] + nums[l]`
      nikalte hain.
    - Agar `sum < target` ho toh `k++`; agar
      `sum > target` ho toh `l--`.
    - Agar `sum == target` ho, toh `List.of(nums[i], nums[j], nums[k], nums[l])`
      ko `ans` mein add karte hain, phir `k++` aur
      `l--` karte hain.
    - Iske baad `while (k < l && nums[k] == nums[k - 1]) k++`
      aur `while (k < l && nums[l] == nums[l + 1]) l--`
      se `k` aur `l` ki duplicate values skip
      karte hain.
  - Sabhi loops khatam hone par `ans` return kar
    dete hain.

- **Edge Cases:**
  - Bade positive/negative numbers se `int`
    overflow ho sakta ho -> `(long)` cast karne
    se `sum` safely `long` mein evaluate hota hai
    (`target` bhi `long` comparison mein promote
    hota hai).
  - Multiple duplicates hon (jaise `[2, 2, 2, 2, 2]`,
    `target = 8`) -> `i`, `j`, `k`, aur `l` ke
    duplicate-skipping loops se `[2, 2, 2, 2]`
    sirf ek hi baar `ans` mein aata hai.
  - Array length `n < 4` ho -> loops nahi chalenge
    aur empty list `[]` return hogi.
  - Koi quadruplet `target` sum nahi banata ->
    empty list `[]` return hogi.

- **Time & Space Complexity:**
  Time: `O(N^3)` (`Arrays.sort` mein `O(N log N)`
  + two nested loops `i` and `j` `O(N^2)` ke
  andar two-pointer `while (k < l)` `O(N)`, overall
  `O(N^3)`) | Space: `O(1)` auxiliary space
  excluding output `ans` (and `O(log N)` sort stack
  in Java `Arrays.sort(int[])`; output list `ans`
  mein `O(K)` unique quadruplets store hote
  hain).

### The "Why" Check
1. **Brute Force:**
   Charon indices `i`, `j`, `k`, `l` (`0 <= i < j < k < l < n`)
   par four nested loops chala kar sum `target`
   check karna aur `Set` se duplicates hatana
   (`O(N^4)`).
2. **Bottleneck:**
   Four nested loops se `O(N^4)` time lagta
   tha, aur `HashMap` + `Set` approach mein har
   `(i, j)` ke liye naya `HashSet` banane aur
   quadruplets sort karne ki extra overhead aati
   thi.
3. **Optimization:**
   Array sort karke `i` aur `j` fix karne ke
   baad `k` aur `l` two pointers chalane aur
   chaaron pointers par duplicates skip karne
   se time `O(N^4)` se `O(N^3)` ho jaata hai aur
   bina `Set` ke unique quadruplets mil jaate
   hain.