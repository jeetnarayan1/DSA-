Leaders in an Array

* **Trigger (Pehchan):**
  Har element ke liye right side ke sabhi elements se
  compare karna hai (element right side ke sabhi elements
  se bada/equal ho) -> **Suffix Max / Right-to-Left Scan**.

* **Core Logic:**
  * Rightmost element (`arr[n-1]`) hamesha leader hota hai;
    usko `maxi` maan kar `lead` mein add karein.
  * `i = n-2` se `0` tak (right se left) loop chalayein.
  * Agar `arr[i] >= maxi` mile, toh `maxi = arr[i]` update
    karein aur `lead` mein add karein.
  * End mein `Collections.reverse(lead)` karke original
    left-to-right order restore kar dein.

* **Edge Cases:**
  * Array mein sirf 1 element ho -> wahi leader hai.
  * Array strictly decreasing ho (jaise `[10, 8, 5, 1]`) ->
    har element leader hoga.
  * Array strictly increasing ho (jaise `[1, 2, 3, 4]`) ->
    sirf last element (`4`) leader hoga.
  * Equal elements ke liye `>=` ya `>` question/platform
    ke rules par depend karta hai (GFG mein `>=` allowed hai).

* **Complexity:**
  Time: `O(N)` (`O(N)` scan + `O(N)` reverse) |
  Space: `O(1)` auxiliary (`O(N)` output list)

### The "Why" Check
1. **Brute Force:**
   Har index `i` ke liye `i+1` se `n-1` tak loop chalakar
   check karein ki kya `arr[i]` sabse bada hai
   (`Time: O(N^2)`).
2. **Bottleneck:**
   Har element ke liye right side ke baaki elements ko
   baar-baar scan karna pad raha tha.
3. **Optimization:**
   Right se left scan karke abhi tak ka maximum (`maxi`)
   track karne se `O(N)` time mein saare leaders mil gaye.

---
