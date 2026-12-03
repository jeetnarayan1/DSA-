## 21. Generate All Subarrays

* **Trigger (Pehchan):**
  Array ke sabhi contiguous subarrays generate karne hon
  (ya sabhi subarrays par condition/sum/max check karna ho)
  -> **Start-End Index Bounds (`i`, `j`) + Subarray Loop (`k`)**.

* **Core Logic:**
  * Outer loop `i` (`0` se `n - 1`) subarray ka starting
    index fix karta hai.
  * Middle loop `j` (`i` se `n - 1`) subarray ka ending
    index fix karta hai (contiguous hone ke kaaran `j >= i`).
  * Inner loop `k` (`i` se `j`) elements collect karke ek
    subarray banata hai aur `ans` mein add karta hai.

* **Edge Cases:**
  * Array empty ho (`n == 0`) -> outer loop nahi chalega,
    empty `ans` list return hogi.
  * Array mein sirf 1 element ho (`[7]`) -> `[[7]]`
    return hoga.
  * Total subarrays count hamesha `n * (n + 1) / 2` hota
    hai (duplicates hone par bhi alag index pairs se alag
    subarrays bante hain).
  * Output size `O(N^3)` tak badhta hai, isliye bade `N`
    par saare subarrays store karne se TLE / MLE aa sakta
    hai.

* **Complexity:**
  Time: `O(N^3)` (total `N*(N+1)/2` subarrays, average
  length `O(N)`) | Space: `O(N^3)` output (`O(N)`
  temporary list)

### The "Why" Check
1. **Brute Force:**
   Yahi standard generation approach hai — har valid
   start `i` aur end `j` pair ke liye `i..j` elements
   nikalna.
2. **Bottleneck:**
   `i` aur `j` ke har pair ke liye `k` loop dobara `i` se
   `j` tak chalana pad raha tha (aur agar sirf sum chahiye
   toh har baar `i..j` add karne par `O(N^3)` lagta hai).
3. **Optimization:**
   Jab sirf subarray sum/property chahiye ho aur list
   nahi banani ho, toh `j` loop ke andar hi running sum
   (`sum += arr[j]`) update karke `k` loop hata sakte
   hain (`Time: O(N^2)`).

---