## 3. Second Largest Element in an Array

* **Trigger (Pehchan):**
  Unsorted array mein second max/min chahiye bina sorting ke
  -> **Single Pass (Two Tracking Variables)**.

* **Core Logic:**
  * `largest = arr[0]` aur `secondLargest = -1` se start karein.
  * Loop mein agar `arr[i] > largest` mile, toh purana `largest`
    ab `secondLargest` ban jayega aur `arr[i]` naya `largest`.
  * Warna agar `arr[i]` `largest` se chhota aur `secondLargest`
    se bada ho, toh sirf `secondLargest` update karein.

* **Edge Cases:**
  * Saare elements same hon (`[5, 5, 5]` -> `-1`).
  * Duplicate largest values hon (`[10, 10, 5]`) ->
    `arr[i] < largest` check zaroori hai.
  * Array mein sirf 1 element ho.
  * Negative numbers hon toh `-1` ki jagah
    `Integer.MIN_VALUE` lena padega.

* **Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Array sort karein (`O(N log N)`) aur end se peeche aate hue
   pehla element dhoondhein jo `arr[n-1]` ke barabar na ho.
   *(Better: 2 loops mein pehle `largest`, phir
   `secondLargest` nikaalna -> `O(2N)`)*
2. **Bottleneck:**
   Sorting extra kaam tha, aur 2-pass mein poora array
   do baar scan karna pad raha tha.
3. **Optimization:**
   Dono variables ko ek hi loop mein track karke
   single pass (`O(N)`) mein answer nikaal liya.

---
