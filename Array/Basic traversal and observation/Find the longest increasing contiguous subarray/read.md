## .Longest Strictly Increasing Subarray

* **Trigger (Pehchan):**
  Contiguous subarray chahiye jo strictly increasing ho
  (`arr[i] > arr[i - 1]`) aur uski max length ya elements
  return karne hon ->
  **Sliding Window / Start-Index Reset on Break**.

* **Core Logic:**
  * `start = 0` current increasing subarray ki shuruat
    track karta hai; `bestStart = 0` aur `maxLen = 1` best
    subarray ka record rakhte hain.
  * `i = 1` se end tak loop chalayein:
    * Agar `arr[i] <= arr[i - 1]` ho toh strictly increasing
      chain toot gayi -> `start = i` se naya subarray shuru.
    * Current length `currLen = i - start + 1` nikaalein;
      agar `currLen > maxLen` ho toh `maxLen` aur
      `bestStart = start` update karein.
  * End mein `bestStart` se `bestStart + maxLen - 1` tak
    elements `result` list mein add karke return karein.

* **Edge Cases:**
  * Array empty ho (`n == 0`) -> `int maxLen = 1;` aur
    `bestStart = 0` se `bestStart + maxLen` `1` banega aur
    `arr[0]` par out-of-bounds error aayega; shuru mein
    `if (n == 0) return result;` add karein.
  * Array mein sirf 1 element ho -> loop nahi chalega,
    wahi 1 element return hoga.
  * Saare elements equal ya decreasing hon (jaise `[4, 4, 4]`)
    -> `start` har step par `i` hoga, `currLen` `1` rahega,
    aur pehla element `[4]` return hoga.
  * Do subarrays ki length same (`currLen == maxLen`) ho
    -> `>` use karne se pehla milne wala subarray rahega
    (`>=` use karne par baad wala update hoga).

* **Complexity:**
  Time: `O(N)` | Space: `O(1)` auxiliary (`O(N)` output list)

### The "Why" Check
1. **Brute Force:**
   Har index `i` se start karke aage tab tak badhein jab
   tak `arr[j] > arr[j - 1]` rahe, aur har valid
   subarray ki length check karein (`Time: O(N^2)`).
2. **Bottleneck:**
   Ek strictly increasing segment ke andar aane wale har
   index se alag se scan shuru karne par kaam repeat
   ho raha tha.
3. **Optimization:**
   Chain break hoti hi sirf `start = i` move karne aur
   `bestStart` + `maxLen` store karne se single pass
   (`O(N)`) mein exact subarray mil gaya.

---
