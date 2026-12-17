## Maximum Subarray Sum At Most X (Variable-Size Sliding Window — Maximum Sum Variant)

- **Trigger (Pehchan):**
  Array (`arr`) mein aise contiguous subarray ka
  **maximum sum** (`res`) nikaalna ho jo diye
  gaye `x` se **zyada na ho** (`sum <= x`, usually
  non-negative elements ke liye) -> **Variable-Size
  Sliding Window (`i` left, `j` right) + Shrink While
  `sum > x` + Track Max `sum`** (`sum += arr[j]`
  karke jab tak `sum > x && i <= j` ho tab tak
  `sum -= arr[i]` aur `i++` karna, phir valid
  window ka `res = Math.max(sum, res)` update
  karna).

- **Variables:**
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `j`: sliding window ka right/end pointer
    (`0` se `n - 1` tak expand hota hai).
  - `i`: sliding window ka left/start pointer
    (`0` se shuru; `sum > x` hone par window
    shrink karne ke liye aage badhta hai).
  - `sum`: current sliding window `[i .. j]`
    ke elements ka running sum (`0` se shuru).
  - `res`: abhi tak milne wale valid (`sum <= x`)
    subarrays ka maximum sum (`0` se shuru;
    dhyaan rahe: pichla `atMostSum` question
    maximum **length** `j - i + 1` nikaalta tha,
    jabki ye snippet maximum **sum** `sum`
    nikaalta hai).

- **Core Logic:**
  - `j = 0`, `i = 0`, `sum = 0`, aur `res = 0`
    se shuru karke `while (j < n)` loop chalate
    hain.
  - Har step mein `sum += arr[j]` se current element
    `arr[j]` window mein add karte hain.
  - Agar `sum > x` ho jaaye, toh `while (sum > x && i <= j)`
    chala kar left end se `sum -= arr[i]` aur
    `i++` karte hain jab tak `sum <= x` na ho
    jaaye (non-negative arrays ke liye left
    element hatane se sum hamesha ghatega ya
    barabar rahega).
  - Ab window `[i .. j]` ka `sum` `x` ya usse
    kam hai, isliye `res = Math.max(sum, res)`
    se maximum valid sum update karte hain, aur
    phir `j++` badhate hain.
  - Loop khatam hone par `res` return kar dete
    hain.

- **Edge Cases:**
  - Sabhi elements `x` se bade hon (jaise `arr = [12, 15]`,
    `x = 10`) -> har step mein `sum > x` par `i`
    `j + 1` tak aage badhega, `sum` `0` ho jaayega,
    aur `res = 0` return hoga.
  - Poore array ka sum `<= x` ho -> `sum > x`
    kabhi true nahi hoga, `sum` poore array ke
    sum tak pahunch jaayega, aur wahi `res` banega.
  - `x < 0` aur non-negative elements hon ->
    koi valid positive/zero window `x` se kam nahi
    hogi aur `0` return hoga.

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
   subarray sum nikalna aur `sum <= x` hone
   par `sum` ka maximum lena (`O(N^2)` running
   sum ya `O(N^3)` three loops).
2. **Bottleneck:**
   Har subarray ka sum alag se ya nested loops
   se nikalne par `O(N^2)` / `O(N^3)` time
   lagta tha.
3. **Optimization:**
   Variable-size sliding window (`i` aur `j`)
   se `j` aage badhaate hue `sum > x` par `i++`
   se window shrink karne aur `Math.max(sum, res)`
   track karne se `O(N)` time aur `O(1)` space
   mein maximum valid sum (`<= x`) mil jaata hai.