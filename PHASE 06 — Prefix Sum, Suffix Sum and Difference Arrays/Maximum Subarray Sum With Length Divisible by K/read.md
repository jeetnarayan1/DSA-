## Maximum Subarray Sum With Length Divisible by K (Sliding Window + DP)

- **Trigger (Pehchan):**
  Array mein aise contiguous subarray ka **maximum sum** nikaalna ho jiski **length `k` se divisible** (`k, 2k, 3k, ...`) ho (negative numbers bhi ho sakte hain) -> **Fixed-Size Sliding Window (size `k`) + Jump-by-`k` DP**.

- **Variables:**
  - `currWindowSum`: current index `i` par khatam hone wale **exact `k` length** ke window `[i - k + 1 .. i]` ka sum.
  - `subarraySum[i]`: index `i` par khatam hone wale valid (`length % k == 0`) subarray ka maximum sum.
  - `maxSum`: poore array ka overall maximum valid sum (`subarraySum[k - 1]` se initialized).

- **Core Logic:**
  - **Asli Idea (Kaise kaam karta hai):** Har valid subarray (length `k, 2k, 3k...`) ek `k`-size block `[i - k + 1 .. i]` par khatam hota hai. Uske peeche ya toh kuch mat jodo (sirf `k` length), ya fir theek `i - k` par khatam hone wala koi purana divisible-by-`k` block jod do (length `k + mk = (m + 1)k`).
  - **Step 1 — Pehla Block:** `0` se `k - 1` tak ke elements jod kar pehla `k`-size window `currWindowSum` banate hain aur usi se `subarraySum[k - 1]` aur `maxSum` initialize karte hain.
  - **Step 2 — Slide & Extend (`i = k` se `n - 1`):** Window ko 1 step aage badhate hain (`currWindowSum += arr[i] - arr[i - k]`). Ab `subarraySum[i] = Math.max(currWindowSum, currWindowSum + subarraySum[i - k])` decide karta hai ki purana `i - k` tak ka sum jodna faydemand hai ya sirf naya `k`-window lena better hai.
  - **Kyun `subarraySum[i - k]` hi sahi hai:** Pehle `i - k < k - 1` hone par `subarraySum[i - k]` default `0` rehta hai, isliye dono options `currWindowSum` hi dete hain (length `k`). Jaise hi `i >= 2k - 1` hota hai, `subarraySum[i - k]` ek valid multiple-of-`k` subarray ka sum ban jaata hai—isliye *sirf* `k, 2k, 3k...` lengths hi combine hoti hain.

- **Edge Cases:**
  - Saare numbers negative hon -> `maxSum` ko `0` nahi, pehli window `currWindowSum` se initialize karne ki wajah se sabse kam negative valid sum sahi return hota hai.
  - `k == n` -> second loop nahi chalta aur poora array (`currWindowSum`) hi answer ban jaata hai.
  - `k == 1` -> `currWindowSum` sirf `arr[i]` ban jaata hai aur ye normal **Kadane's Algorithm** ki tarah kaam karta hai.
  - Large sums -> `long` use karne se `int` overflow avoid hota hai.

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(N)` (`subarraySum` array ke liye)

### The "Why" Check
1. **Brute Force:**
   Har `(l, r)` subarray jahan `(r - l + 1) % k == 0` ho, uska sum nikal kar maximum lena (`O(N^2)` / `O(N^3)`).
2. **Bottleneck:**
   Har index `i` ke liye peeche `k, 2k, 3k...` ke saare blocks dobara jodkar check karne padte the.
3. **Optimization:**
   Sliding window se current `k`-block ka sum `O(1)` mein milta hai, aur `subarraySum[i - k]` DP se peeche ke saare valid multiples ka best sum ek hi lookup mein jud jaata hai.