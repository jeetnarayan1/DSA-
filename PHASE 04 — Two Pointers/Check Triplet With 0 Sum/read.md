- **Core Variables:**
  - `n`: input array `arr` ki length (`arr.length`).
  - `i`: outer loop index (`0` se `n - 1`) jo triplet ke pehle element `arr[i]` ko fix karta hai.
  - `set`: `HashSet<Integer>` jo current `i` ke liye abhi tak dekhe gaye elements (`arr[i + 1]` se `arr[j - 1]`) ko `O(1)` lookup ke liye store karta hai.
  - `j`: inner loop index (`i + 1` se `n - 1`) jo triplet ka doosra element `arr[j]` consider karta hai.
  - `target`: teesra required element `-(arr[i] + arr[j])` taaki teeno ka sum `0` ho (`arr[i] + arr[j] + target == 0`).

- **Core Logic:**
  - Outer loop mein `arr[i]` ko fix karke ek naya `HashSet<Integer> set` banate hain taaki har `i` ke liye fresh pair search ho.
  - Inner loop (`j = i + 1` se `n - 1`) mein `arr[i]` aur `arr[j]` fix hone par teesri value `int target = -(arr[i] + arr[j])` nikaalte hain.
  - Agar `set.contains(target)` true milta hai, toh `arr[i]`, `arr[j]`, aur `target` ka sum `0` ban raha hai—turant `return true` kar dete hain.
  - Match na mile toh `set.add(arr[j])` karke `arr[j]` ko future `j` iterations ke liye `set` mein add kar dete hain.
  - Saare `i` aur `j` pairs check karne ke baad bhi koi zero-sum triplet na mile toh `return false` karte hain.

## Zero-Sum Triplets in Array (Sort + Outer Fix + Two Pointers)

- **Trigger (Pehchan):**
  Array mein aise teen elements (`triplet`) ka
  existence check karna ho jinka sum **`0`** ho
  (`arr[i] + arr[j] + arr[k] == 0`) -> **Sort
  Array + Fix First Element (`i`) + Two Pointers
  (`j` left se, `k` right se)** (`Arrays.sort(arr)`
  ke baad `0` se `n - 3` tak `arr[i]` fix karke
  `j = i + 1`, `k = n - 1` par `sum < 0` par `j++`,
  `sum > 0` par `k--`, aur `sum == 0` par `true`
  return karna).

- **Variables:**
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `i`: outer loop index (`0` se `n - 3`) jo
    triplet ke pehle element `arr[i]` ko fix
    karta hai (`j` aur `k` ke liye kam se kam
    do elements bachne chahiye).
  - `j`: left pointer (`i + 1` se start hota hai,
    chhote/bade elements ki taraf `sum` badhane
    ke liye aage badhta hai).
  - `k`: right pointer (`n - 1` se start hota
    hai, `sum` ghatane ke liye peeche aata hai).
  - `sum`: current triplet `arr[i] + arr[j] + arr[k]`
    ka yog.

- **Core Logic:**
  - Pehle `Arrays.sort(arr)` se array ko
    non-decreasing order mein sort karte hain
    taaki two pointers se sum ko systematically
    adjust kiya ja sake.
  - Outer loop `i = 0` se `n - 3` (`i < n - 2`)
    tak chalta hai aur `arr[i]` ko fix karta hai.
  - Har `i` ke liye `j = i + 1` aur `k = n - 1`
    set karke `while (j < k)` loop chalate hain:
    - `sum = arr[i] + arr[j] + arr[k]` nikaalte
      hain.
    - Agar `sum == 0` ho, toh valid zero-sum
      triplet mil gaya—turant `return true` kar
      dete hain.
    - Agar `sum < 0` ho, toh sum badhane ke liye
      `j++` karte hain.
    - Agar `sum > 0` ho, toh sum ghatane ke liye
      `k--` karte hain.
  - Sabhi `i` aur `(j, k)` pairs check karne ke
    baad bhi koi zero-sum triplet na mile toh
    `return false` karte hain.

- **Edge Cases:**
  - Array size `n < 3` ho (jaise `[]`, `[1]`,
    `[2, -2]`) -> `i < n - 2` false hoga aur
    `false` return hoga.
  - Duplicate values array mein hon (jaise
    `[-1, -1, 2]` ya `[0, 0, 0]`) -> `sum == 0`
    par pehle hi `true` return ho jaata hai.
  - Saare elements positive (`> 0`) ya saare
    negative (`< 0`) hon -> `sum` kabhi `0` nahi
    banega aur `false` return hoga.

- **Time & Space Complexity:**
  Time: `O(N^2)` (`Arrays.sort` mein `O(N log N)`
  + outer loop `O(N)` ke andar inner two-pointer
  `while (j < k)` `O(N)`, overall `O(N^2)`) |
  Space: `O(1)` auxiliary space (in-place sort
  aur constant pointer/sum variables; note: Java
  `Arrays.sort(int[])` Dual-Pivot Quicksort use
  karta hai jiska stack depth `O(log N)` hota hai).

### The "Why" Check
1. **Brute Force:**
   Teeno indices `i`, `j`, `k` (`0 <= i < j < k < n`)
   par three nested loops chala kar `arr[i] + arr[j] + arr[k] == 0`
   check karna (`O(N^3)`).
2. **Bottleneck:**
   Three nested loops se `O(N^3)` time lagta
   tha, jabki `HashSet` approach mein har `i` ke
   liye naya `HashSet` banane se `O(N)` extra
   space lagti thi.
3. **Optimization:**
   Array sort karke har fixed `arr[i]` ke liye
   `j` aur `k` two pointers chalane se time
   `O(N^3)` se `O(N^2)` ho jaata hai aur `HashSet`
   ki `O(N)` extra space bhi bach jaati hai.