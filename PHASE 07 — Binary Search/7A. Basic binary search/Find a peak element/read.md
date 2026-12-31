## Find Peak Element (Binary Search on Slope)

- **Trigger (Pehchan):**
  **Unsorted array** mein koi bhi aisa element dhoondhna ho jo apne dono neighbors se strictly bada (`arr[i] > arr[i-1]` aur `arr[i] > arr[i+1]`) ho -> **Binary Search (slope direction dekh kar)**.

- **Variables:**
  - `low`, `high`: inner search range (`1` se `n - 2`), kyunki `0` aur `n - 1` boundaries pehle hi check ho chuki hain.
  - `mid`: beech ka index (`low + (high - low) / 2` taaki integer overflow na ho).

- **Core Logic:**
  - **Edge checks pehle:** `n == 1`, `arr[0] > arr[1]`, aur `arr[n - 1] > arr[n - 2]` pehle handle kar lete hain, taaki loop mein `mid - 1` aur `mid + 1` kabhi out-of-bounds na hon.
  - **Peak mila:** Agar `arr[mid]` apne dono neighbors (`mid - 1` aur `mid + 1`) se bada hai, toh `mid` seedha return kar do.
  - **Chadhayi (increasing slope):** Agar `arr[mid] > arr[mid - 1]` aur `arr[mid] < arr[mid + 1]` hai, toh graph upar ja raha hai—right side mein peak milna तय hai -> `low = mid + 1`.
  - **Utrayi ya valley (`else`):** Agar `mid` neeche girte slope par ya gaddhe (valley) mein hai, toh left side mein peak ki taraf jao -> `high = mid - 1`.

- **Edge Cases:**
  - `n == 1` -> single element khud peak hai, seedha `0` return hota hai.
  - Strictly increasing / decreasing array -> pehle ke boundary checks `n - 1` ya `0` return kar dete hain.
  - Multiple peaks hon -> ye approach koi bhi ek valid peak return karegi (saare nahi).
  - Adjacent equal elements (duplicates) -> agar `arr[mid] == arr[mid - 1]` ya `arr[mid + 1]` ho toh `else` branch blindly left ja sakta hai (strictly distinct neighbors assume karke ye logic banaya gaya hai).

- **Time & Space Complexity:**
  Time: `O(log N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har index `i` ko uske left aur right neighbor se compare karna (`O(N)`).
2. **Bottleneck:**
   Har element ek-ek karke check kar rahe the, jabki hamein *sirf ek* peak chahiye.
3. **Optimization:**
   Binary search mein sorted array zaroori nahi—bas ek half discard karne ki condition chahiye. Yahan **slope** ki direction dekh kar har step mein search space aadha ho jaata hai (`O(log N)`).