## Floor Square Root of N (Binary Search on Answer)

- **Trigger (Pehchan):**
  Ek integer `n` ka **floor square root** (`⌊√n⌋`, yani woh sabse bada integer `x` jiska `x² <= n` ho) bina `Math.sqrt()` use kiye nikaalna ho -> **Binary Search on Answer (`1` se `n` tak)**.

- **Variables:**
  - `low`, `high`: possible answer range (`1` se `n`).
  - `mid`: current guess jispar check kar rahe hain ki ye `√n` se chhota hai, bada hai, ya exact barabar.

- **Core Logic:**
  - **Range monotonic hai:** Agar kisi `mid` ka square `n` se bada hai, toh usse bade sabhi numbers ka square bhi `n` se bada hoga—isliye hum `1` se `n` ke beech binary search laga sakte hain.
  - **Kyun `n / mid` use kiya (`mid * mid` ki jagah):** Bade `n` par `mid * mid` `int` limit cross karke **overflow** ho sakta hai. `mid <= n / mid` wahi check bina overflow ke safely karta hai.
  - **Direction decision:**
    - `mid == n / mid` -> exact match mil gaya, par dhyan rahe integer division floor karta hai (e.g., `n = 5, mid = 2`: `5 / 2 == 2`), jo floor sqrt ke liye bhi bilkul sahi answer hai, isliye seedha `return mid`.
    - `mid < n / mid` -> `mid` chhota hai, shayad isse bada valid answer right mein ho -> `low = mid + 1`.
    - `mid > n / mid` -> `mid` bada ho gaya -> `high = mid - 1`.
  - **Kyun end mein `return high`:** Loop `low > high` par rukta hai. Us waqt `high` woh **aakhiri chhota/valid integer** hota hai jiska square `<= n` tha, aur `low` pehla invalid integer—isliye `high` hi exact floor sqrt hai.

- **Edge Cases:**
  - `n == 0` -> `low = 1, high = 0`, loop nahi chalta aur `high` (`0`) sahi return hota hai.
  - `n == 1` -> `mid = 1`, `1 == 1 / 1` se seedha `1` return hota hai.
  - Bade `n` (jaise `Integer.MAX_VALUE`) -> `mid + (high - low) / 2` aur `n / mid` dono `int` overflow se bachate hain.
  - Non-perfect square (jaise `n = 8`) -> `mid = 2` par `low = 3`, phir `mid = 3` par `8 / 3 = 2` (`3 > 2`) hone se `high = 2` ho kar loop rukta hai aur `2` return hota hai.

- **Time & Space Complexity:**
  Time: `O(log N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   `1` se start karke `i * i <= n` tak ek-ek number check karna (`O(√N)`).
2. **Bottleneck:**
   Bade `n` ke liye linear steps lagte hain aur `i * i` overflow kar sakta hai.
3. **Optimization:**
   Answer space `[1, n]` par binary search karke `O(log N)` mein pahunch jaate hain, aur `n / mid` check se overflow bhi avoid hota hai.