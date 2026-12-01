## 11. Remove Element (In-Place)

* **Trigger (Pehchan):**
  Array se specific value (`val`) hatani hai bina extra
  space ke (`O(1)`) aur bache hue elements ka count return
  karna hai -> **Two Pointers (Fast & Slow)**.

* **Core Logic:**
  * Ek slow pointer (`pointer = 0`) rakhein jo next valid
    position track kare.
  * Fast pointer (`i`) se array scan karein: jab bhi
    `arr[i] != val` mile, usko `arr[pointer]` par rakhein
    (swap ya overwrite) aur `pointer++` kar dein.
  * number of swap batayega valid number of element to swap count karen
  * End mein `pointer` hi valid elements ka count hoga.

* **Edge Cases:**
  * Array empty ho (`n == 0`) -> `0` return hoga.
  * Saare elements `val` ke barabar hon -> `0` return hoga.
  * Koi bhi element `val` na ho -> `n` return hoga.
  * Valid elements ke baad array mein kya bacha hai, wo
    matter nahi karta.

* **Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Ek naya array/list banayein, saare non-`val` elements
   usmein daalein, aur original array mein wapas copy kar
   dein (`Time: O(2N), Space: O(N)`).
2. **Bottleneck:**
   Extra `O(N)` memory waste ho rahi thi aur elements ko
   do baar copy karna pad raha tha.
3. **Optimization:**
   Fast & Slow pointers use karke valid elements ko aage
   place kar diya, jisse single pass (`O(N)`) aur `O(1)`
   space mein kaam ho gaya.

---
