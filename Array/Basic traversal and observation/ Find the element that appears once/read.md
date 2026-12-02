Single Element in a Sorted Array

* **Trigger (Pehchan):**
  Sorted array mein har element 2 baar aata hai, sirf ek
  element 1 baar -> **Binary Search on Index Parity**
  (`O(log N)` time).

* **Core Logic:**
  * Single element se pehle har pair `(even, odd)` index
    par hota hai; uske baad `(odd, even)` par shift ho
    jata hai.
  * `mid` nikaalein; agar `mid` odd hai toh `mid--` karke
    even bana lein.
  * Agar `arr[mid] == arr[mid + 1]` hai, matlab left side
    sahi hai -> single element right mein hai (`low = mid + 2`).
  * Warna pattern toot chuka hai -> single element `mid`
    par ya left mein hai (`high = mid`).

* **Edge Cases:**
  * Array mein sirf 1 element ho (`low == high`) -> loop
    nahi chalega, seedha `arr[0]` return hoga.
  * Single element bilkul start (`index 0`) ya bilkul end
    (`index n-1`) par ho -> `mid` even hone ki wajah se
    `mid + 1` kabhi out-of-bounds nahi hoga.

* **Complexity:**
  Time: `O(log N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Poore array ka XOR le lein ya adjacent elements check
   karein (`Time: O(N), Space: O(1)`).
2. **Bottleneck:**
   Array sorted diya tha, par `O(N)` scan us sorted
   property ka fayda nahi utha raha tha.
3. **Optimization:**
   Index parity (`even/odd` pairs) ke base par har step
   mein aadha array discard karke `O(log N)` mein answer
   nikaal liya.

---
