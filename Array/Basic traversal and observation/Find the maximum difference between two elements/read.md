##  Maximum Difference Between Increasing Elements (`arr[j] - arr[i]`, `i < j`)

* **Trigger (Pehchan):**
  `i < j` condition ke saath `arr[j] - arr[i]` ka maximum
  value chahiye (baad wale element mein se pehle ka chhota
  element ghatana hai) ->
  **Running Minimum (Prefix Min) + Single Pass**.

* **Core Logic:**
  * `mini = arr[0]` (abhi tak ka sabse chhota element)
    aur `ans = -1` rakhein.
  * `i = 1` se end tak loop chalayein:
    * Agar `arr[i] <= mini` ho, toh `mini = arr[i]` update
      karein (kyunki ab aage ke liye isse chhota/equal
      element mil chuka hai).
    * Warna (`arr[i] > mini`), `arr[i] - mini` ek valid
      difference hai -> `ans = Math.max(ans, arr[i] - mini)`.
  * End mein `ans` return karein.

* **Edge Cases:**
  * Array strictly decreasing / non-increasing ho (jaise
    `[9, 4, 3, 2]`) -> `else` kabhi nahi chalega, `-1`
    return hoga.
  * Array mein sirf 1 element ho -> loop nahi chalega,
    `-1` return hoga.
  * Duplicate minimums hon (`arr[i] <= mini`) -> `mini`
    update kar dena chahiye taaki aage bade elements ke
    saath valid difference nikal sake.
  * Difference `0` kab aayega: jab `arr[i] > mini` na ho,
    toh is code mein `0` ki jagah `-1` aata hai (LeetCode
    121 Best Time to Buy and Sell Stock mein `0` hota hai,
    LeetCode 2016 mein `-1`).

* **Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har `i` (`0` se `n-1`) ke liye har `j > i` par loop
   chalakar `arr[j] - arr[i]` ka max nikaalein
   (`Time: O(N^2)`).
2. **Bottleneck:**
   Har index `j` ke liye usse pehle ke saare elements mein
   sabse chhota element dobara dhoondhna pad raha tha.
3. **Optimization:**
   Left side ka running minimum (`mini`) ek hi variable
   mein track karke har element ke liye `O(1)` mein best
   difference nikaal liya (`O(N)` time, `O(1)` space).

---
