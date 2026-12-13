## Two Sum II — Input Array Is Sorted (Two Pointers on Sorted Array)

- **Trigger (Pehchan):**
  Sorted array (`numbers`) mein aise do elements
  dhoondhne hon jinka sum `target` ke barabar ho
  aur unke 1-based indices (`i + 1`, `j + 1`)
  return karne hon -> **Two Pointers (`i` start se,
  `j` end se) on Sorted Array** (`sum == target`
  par answer store karke `break`, `sum < target`
  par sum badhane ke liye `i++`, aur `sum > target`
  par sum ghatane ke liye `j--`).

- **Variables:**
  - `n`: input array `numbers` ki length
    (`numbers.length`).
  - `i`: left pointer (`0` se start hota hai,
    chhote elements ki taraf badhta hai).
  - `j`: right pointer (`n - 1` se start hota
    hai, bade elements ki taraf ghatta hai).
  - `ans`: `new int[2]` array jisme matched pair
    ke 1-based indices `i + 1` aur `j + 1` store
    hote hain.
  - `sum`: current pair `numbers[i] + numbers[j]`
    ka yog.

- **Core Logic:**
  - Kyunki `numbers` sorted hai, `numbers[i]`
    sabse chhota available element hai aur
    `numbers[j]` sabse bada available element hai.
  - `while (i < j)` loop mein `sum = numbers[i] + numbers[j]`
    nikalte hain:
    - Agar `sum == target` ho, toh `ans[0] = i + 1`
      aur `ans[1] = j + 1` set karke `break` kar
      dete hain.
    - Agar `sum < target` ho, toh sum badhane ke
      liye `i++` karte hain (kyunki `j` ko
      ghatane se sum aur kam hoga).
    - Agar `sum > target` ho, toh sum ghatane ke
      liye `j--` karte hain (kyunki `i` ko
      badhane se sum aur zyada hoga).
  - Loop ke baad `ans` return kar dete hain.

- **Edge Cases:**
  - Output 1-based indexing maangta hai -> `i + 1`
    aur `j + 1` store kiya gaya hai (`0`-based
    nahi).
  - Negative numbers ya duplicates sorted array
    mein hon -> `i < j` aur `<` / `>` sum comparison
    dono cases ko sahi handle karta hai.
  - Agar koi pair na mile -> `ans` `[0, 0]`
    return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (har step mein `i` badhta hai ya
  `j` ghatta hai, isliye maximum `N` iterations)
  | Space: `O(1)` (`ans` fixed size `2` ka hai,
  koi `HashMap` ya extra array nahi chahiye).

### The "Why" Check
1. **Brute Force:**
   Har pair `(i, j)` (`0 <= i < j < n`) par
   nested loop chala kar `numbers[i] + numbers[j] == target`
   check karna (`O(N^2)`).
2. **Bottleneck:**
   Sorted order ka faayda na uthane se `O(N^2)`
   pairs check karne padte the, aur `HashMap` use
   karne par `O(N)` extra space lagti thi.
3. **Optimization:**
   Sorted property par two pointers (`i` aur `j`)
   chalane se `O(N)` time aur `O(1)` extra space
   mein exact pair mil jaata hai.