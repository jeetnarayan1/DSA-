## 9. Move All Zeros to End

* **Trigger (Pehchan):**
  Array mein specific elements (zeros) ko end mein bhejna hai,
  baaki elements ka relative order maintain rakhte hue, bina
  extra space ke -> **Two Pointers (Same Direction)**.

* **Core Logic:**
  * Pehle loop se sabse pehle `0` ka index (`j`) dhoondhein.
  * Agar koi `0` nahi mila (`j == -1`), toh array already
    sorted/set hai, kuch nahi karna.
  * `i = j + 1` se end tak loop chalayein: jab bhi non-zero
    (`arr[i] != 0`) mile, usko `arr[j]` (zero) ke saath swap
    karein aur `j++` kar dein.

* **Edge Cases:**
  * Array mein koi `0` na ho -> `j == -1` check zaroori hai.
  * Saare elements `0` hon -> koi swap nahi hoga.
  * Saare `0` pehle se end mein hon -> koi swap nahi hoga.
  * Array mein sirf 1 element ho.

* **Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Ek `ArrayList` mein saare non-zero elements store karein,
   baaki positions par `0` daalein, aur original array mein
   wapas copy kar dein (`Time: O(2N), Space: O(N)`).
2. **Bottleneck:**
   Extra `O(N)` memory waste ho rahi thi aur elements ko
   baar-baar copy karna pad raha tha.
3. **Optimization:**
   Two Pointers (`j` zero track karne ke liye aur `i` non-zero
   dhoondhne ke liye) use karke in-place swap se `O(1)` space
   mein kaam ho gaya.

---
