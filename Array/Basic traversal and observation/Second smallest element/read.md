## 4. Second Smallest Element in an Array

* **Trigger (Pehchan):**
  Unsorted array mein second minimum element chahiye bina
  sorting ke -> **Single Pass (Two Tracking Variables)**.

* **Core Logic:**
  * `smallest = arr[0]` aur `secondSmallest = Integer.MAX_VALUE`
    se start karein.
  * Loop mein agar `arr[i] < smallest` mile, toh purana
    `smallest` ab `secondSmallest` ban jayega aur `arr[i]`
    naya `smallest`.
  * Warna agar `arr[i]` `smallest` se bada aur `secondSmallest`
    se chhota ho, toh sirf `secondSmallest` update karein.

* **Edge Cases:**
  * Saare elements same hon (`[5, 5, 5]` -> `-1`).
  * Duplicate smallest values hon (`[2, 2, 5]`) ->
    `arr[i] > smallest` check zaroori hai.
  * Array mein sirf 1 element ho.
  * Negative numbers bhi easily handle ho jayenge kyunki
    `Integer.MAX_VALUE` use kiya hai.

* **Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Array sort karein (`O(N log N)`) aur start se aage badhte
   hue pehla element dhoondhein jo `arr[0]` ke barabar na ho.
   *(Better: 2 loops mein pehle `smallest`, phir
   `secondSmallest` nikaalna -> `O(2N)`)*
2. **Bottleneck:**
   Sorting extra kaam tha, aur 2-pass mein poora array
   do baar scan karna pad raha tha.
3. **Optimization:**
   Dono variables ko ek hi loop mein track karke
   single pass (`O(N)`) mein answer nikaal liya.

---
