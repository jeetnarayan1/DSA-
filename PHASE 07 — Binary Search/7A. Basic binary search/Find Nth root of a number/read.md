## Find Nth Root of M (Binary Search on Answer)

- **Trigger (Pehchan):**
  Ek integer `x` dhoondhna ho jiska `x^n == m` ho (exact integer root, warna `-1`) -> **Binary Search on Answer (`1` se `m` tak)**.

- **Variables:**
  - `low`, `high`: possible answer range (`1` se `m`).
  - `mid`: current guess jiski `n`-th power check ho rahi hai.
  - `val`: `power(mid, m, n)` se mila result (`mid^n`, ya `m` se bada hote hi early stop value).

- **Core Logic:**
  - **Range monotonic hai:** `mid` badhega toh `mid^n` bhi badhega. Isliye `1` se `m` ke beech binary search karke `O(log M)` guesses mein exact root mil jaata hai.
  - **Early stop in `power()` (`if (res > number) return res;`):** Hamein exact `mid^n` ki value se matlab nahi hai—sirf itna jaanna hai ki ye `m` se chhota hai, barabar hai, ya bada hai. Jaise hi `res` `m` ko cross kare, loop wahin rok dete hain taaki faltu multiplication aur overflow ka risk kam ho.
  - **Direction decision:**
    - `val == m` -> exact `n`-th root mil gaya -> `return mid`.
    - `val < m` -> `mid` chhota hai, bada guess try karo -> `low = mid + 1`.
    - `val > m` -> `mid` bada ho gaya, chhota guess try karo -> `high = mid - 1`.
  - **Match nahi mila:** Loop `low > high` par rukta hai aur koi exact integer root nahi mila toh `-1` return hota hai.

- **Edge Cases:**
  - **`m == 0`:** Seedha `0` return hota hai (`0^n = 0`).
  - **`int` overflow risk (`power` helper):** `res` ko `int` rakha hai; bade `m` aur `n` par `res *= base` ek hi step mein `Integer.MAX_VALUE` cross karke negative ban sakta hai, jisse `res > number` fail ho jayega. Safe fix: `power` mein `long res = 1;` aur `long` return type use karein (ya `res > number / base` check lagayein).
  - **`n == 0` check:** Standard constraints mein `n >= 1` hota hai; mathematically `x^0 = 1` hota hai (isliye `n == 0` par `return m` sirf `m == 1` par sahi baithta hai).

- **Time & Space Complexity:**
  Time: `O(N * log M)` (binary search `O(log M)` × `power()` loop `O(N)`) | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   `1` se `m` tak har number `i` ki `n`-th power nikaal kar `i^n == m` check karna (`O(M * N)`).
2. **Bottleneck:**
   Bade `m` par linearly saare numbers check karna slow tha aur poori `mid^n` calculate karne se overflow ho sakta tha.
3. **Optimization:**
   Sorted answer space `[1, m]` par binary search se checks `O(log M)` ho gaye, aur `power()` mein `res > number` par early stop ne unnecessary calculation rok diya.