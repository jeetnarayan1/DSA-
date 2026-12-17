## Longest Subarray With Sum At Most K (Variable-Size Sliding Window)

- **Trigger (Pehchan):**
  Array (`arr`) mein aise contiguous subarray
  ki **maximum length** (`res`) nikaalni ho
  jiska sum diye gaye `k` se **zyada na ho**
  (`sum <= k`, usually non-negative/positive
  elements ke liye) -> **Variable-Size Sliding
  Window (`i` left, `j` right) + Shrink While
  `sum > k`** (`sum += arr[j]` karke jab tak
  `sum > k && i <= j` ho tab tak `sum -= arr[i]`
  aur `i++` karna, phir `res = Math.max(res, j - i + 1)`
  se window length update karna).

- **Variables:**
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `sum`: current sliding window `[i .. j]`
    ke elements ka running sum (`0` se shuru).
  - `res`: abhi tak milne wale valid (`sum <= k`)
    subarray ki maximum length (`0` se shuru).
  - `i`: sliding window ka left/start pointer
    (`0` se shuru; `sum > k` hone par aage
    badhta hai taaki window shrink ho sake).
  - `j`: sliding window ka right/end pointer
    (`0` se `n - 1` tak expand hota hai).

- **Core Logic:**
  - `sum = 0`, `res = 0`, `i = 0`, aur `j = 0`
    se shuru karke `while (j < n)` loop chalate
    hain.
  - Har step mein `sum += arr[j]` se naya element
    `arr[j]` window mein add karte hain.
  - Agar `sum > k` ho jaaye, toh `while (sum > k && i <= j)`
    chala kar left end se `sum -= arr[i]` aur
    `i++` karte hain jab tak `sum <= k` na ho
    jaaye (note: agar array mein negative numbers
    hon toh `sum -= arr[i]` se sum kabhi-kabhi
    badh bhi sakta hai, isliye ye shrinking
    logic non-negative arrays ke liye exact
    maana jaata hai).
  - Ab window `[i .. j]` valid (`sum <= k`) hai,
    toh uski length `j - i + 1` nikaal kar
    `res = Math.max(res, j - i + 1)` update
    karte hain, aur phir `j++` badhate hain.
  - Loop khatam hone par `res` return kar dete
    hain.

- **Edge Cases:**
  - Kisi bhi single element ki value `k` se badi
    ho (jaise `arr = [10, 20]`, `k = 5`) ->
    har `j` par `sum` `> k` hoga, `i` `j + 1`
    tak aage badh jaayega, `j - i + 1` `0` hoga,
    aur `res = 0` return hoga.
  - Poore array ka sum `<= k` ho -> `sum > k`
    kabhi true nahi hoga, `i` `0` hi rahega,
    aur `res = n` return hoga.
  - `k < 0` aur non-negative elements hon ->
    koi valid subarray nahi banega aur `0`
    return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (`j` `0` se `n - 1` tak `N` baar
  chalta hai aur `i` bhi poore array mein
  maximum `N` baar aage badhta hai; har element
  `sum` mein once add aur at most once subtract
  hota hai) | Space: `O(1)` (sirf constant
  integer variables use ho rahe hain, koi extra
  array ya map nahi).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` (`0` se `n - 1`) aur
   ending index `j` (`i` se `n - 1`) ke liye
   subarray sum nikalna aur `sum <= k` hone
   par `j - i + 1` ka maximum lena (`O(N^2)`
   running sum ya `O(N^3)` three loops).
2. **Bottleneck:**
   Har `(i, j)` pair ya subarray ko shuru se
   check karne se `O(N^2)` / `O(N^3)` time
   lagta tha.
3. **Optimization:**
   Variable-size sliding window (`i` aur `j`)
   se `j` badhaate hue `sum > k` par `i++` se
   window shrink karne se `O(N)` time aur
   `O(1)` space mein maximum window length mil
   jaati hai.