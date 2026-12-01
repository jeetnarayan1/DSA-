## 5. Reverse an Array

* **Trigger (Pehchan):**
  Array ko bina extra space ke (in-place) ulta karna hai
  -> **Two Pointers (Opposite Ends) / Half-Array Swap**.

* **Core Logic:**
  * Loop sirf aadhe array (`0` se `n/2`) tak chalayein.
  * Har step par start ke element (`arr[i]`) ko end ke
    mirror element (`arr[n - i - 1]`) ke saath swap karein.

* **Edge Cases:**
  * Array empty ho (`n == 0`) ya sirf 1 element ho (`n == 1`)
    -> loop nahi chalega, array safe rahega.
  * Odd length array (jaise `n = 5`) -> middle element
    apni jagah par hi rahega, usko swap karne ki zaroorat nahi.

* **Complexity:**
  Time: `O(N)` (`N/2` swaps) | Space: `O(1)`

