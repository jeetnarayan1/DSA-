## Maximum Average Subarray of Size K (Fixed-Size Sliding Window — Precomputed First Window)

- **Trigger (Pehchan):**
  Array (`arr`) ke har contiguous subarray of
  length `k` ka **average** (`sum / k`) nikalna
  ho aur unhe ek `double[]` array mein return
  karna ho -> **Fixed-Size Sliding Window with
  Initial Window Sum** (pehle `0` se `k - 1` tak
  ki window ka `windowSum` nikaal kar `result[0]`
  bharna, phir `i = k` se `n - 1` tak har step
  mein `windowSum += arr[i] - arr[i - k]` se
  window slide karke `result[i - k + 1] = windowSum / k`
  store karna).

- **Variables:**
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `result`: output `double[]` array of size
    `n - k + 1` (total `k`-sized subarrays ki
    ginti), jisme har window ka average store
    hota hai.
  - `windowSum`: `double` variable jo current
    `k`-length window ke elements ka sum hold
    karta hai (`double` isliye taaki division
    `windowSum / k` mein decimal precision
    bni rahe).
  - `i`: pehle loop mein `0` se `k - 1` tak
    initial window sum banane ke liye aur
    doosre loop mein `k` se `n - 1` tak naye
    incoming element ko point karne wala index.
  - `arr[i - k]`: pichli window ka outgoing
    leftmost element jo naya `arr[i]` add
    hote hi `windowSum` se subtract hota hai.

- **Core Logic:**
  - Pehle `if (n < k || k <= 0) return new double[0];`
    se invalid inputs (`k <= 0` ya array ki
    length `k` se kam hone par koi `k`-sized
    subarray nahi ban sakta) handle karte hain.
  - `result = new double[n - k + 1]` aur
    `windowSum = 0` initialize karte hain.
  - **Step 1 (First Window):** `for (int i = 0; i < k; i++)`
    se pehle `k` elements ka sum nikaal kar
    `result[0] = windowSum / k` store karte
    hain.
  - **Step 2 (Slide Window):** `for (int i = k; i < n; i++)`
    loop mein har naye element `arr[i]` ke liye
    purana bahar jaata element `arr[i - k]`
    ghatate hain: `windowSum += arr[i] - arr[i - k]`,
    aur `result[i - k + 1] = windowSum / k`
    par average save karte hain.
  - Loop khatam hone par `result` return kar
    dete hain.

- **Edge Cases:**
  - `n < k` ya `k <= 0` ho (jaise `arr = [5]`,
    `k = 2` ya `k = 0`) -> empty `double[0]`
    return hota hai.
  - `k == n` ho -> `result` ki size `1` (`n - n + 1`)
    hoti hai, pehla loop poore array ka sum
    nikaalta hai, doosra loop nahi chalta, aur
    `[poora_sum / n]` return hota hai.
  - `k == 1` ho -> har element ka average wahi
    element (`double` mein) aata hai aur
    `result` ki size `n` hoti hai.
  - Negative elements ya `double` division
    hon -> `windowSum` `double` hone ke kaaran
    `windowSum / k` exact floating-point average
    deta hai (`int` division truncation nahi
    hota).

- **Time & Space Complexity:**
  Time: `O(N)` (first loop `k` steps + second
  loop `n - k` steps = total `N` window updates,
  har step `O(1)`) | Space: `O(N)` (`result`
  output array of size `n - k + 1` ke liye;
  auxiliary space `O(1)` hai).

### The "Why" Check
1. **Brute Force:**
   Har starting index `start` (`0` se `n - k`)
   se shuru karke agle `k` elements ka sum
   inner loop se nikalna aur `sum / k` karke
   `result[start]` mein rakhna (`O(N * K)`).
2. **Bottleneck:**
   Har nayi window ke liye `k` elements ko
   shuru se dobara add karne se `O(N * K)` time
   lagta tha, jabki adjacent windows mein `k - 1`
   elements same hote hain.
3. **Optimization:**
   Pehli window ka sum nikaalne ke baad har
   step mein `windowSum += arr[i] - arr[i - k]`
   se `O(1)` mein window slide karne se time
   `O(N * K)` se `O(N)` ho jaata hai aur `double`
   use karne se precision bhi bani rehti hai.