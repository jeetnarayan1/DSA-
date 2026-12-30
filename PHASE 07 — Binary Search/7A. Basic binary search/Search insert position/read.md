## Search Insert Position (Binary Search — Lower Bound)

- **Trigger (Pehchan):**
  **Sorted array** mein target `k` ka index dhoondhna ho, aur agar `k` present na ho toh woh **sahi index** return karna ho jahan `k` ko insert karne se array sorted hi rahe -> **Binary Search**.

- **Variables:**
  - `low`, `high`: current search range ki boundaries (`0` se `n - 1`).
  - `mid`: beech ka index (`low + (high - low) / 2` taaki integer overflow na ho).

- **Core Logic:**
  - **Normal search:** Agar `arr[mid] == k` mil jaye toh seedha `mid` return karte hain; chhota ho toh right (`low = mid + 1`), bada ho toh left (`high = mid - 1`) jaate hain.
  - **Kyun `return high + 1` (ya `low`):** Jab `k` nahi milta, toh loop `low == high + 1` par rukta hai. Us waqt `high` us **aakhiri element** par hota hai jo `k` se chhota tha, isliye `k` ki sahi jagah uske theek baad (`high + 1`) banti hai.

- **Edge Cases:**
  - `k` sabhi elements se chhota ho -> `high` `-1` ban kar rukta hai, isliye `high + 1 = 0` return hota hai.
  - `k` sabhi elements se bada ho -> `high` `n - 1` par rehta hai, isliye `high + 1 = n` (last ke baad) return hota hai.
  - Empty array (`n == 0`) -> loop nahi chalta aur `high + 1 = 0` return hota hai.

- **Time & Space Complexity:**
  Time: `O(log N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Index `0` se linear scan karke pehla element dhoondhna jo `arr[i] >= k` ho (`O(N)`).
2. **Bottleneck:**
   Sorted array hone ke bawajood har element ek-ek karke check ho raha tha.
3. **Optimization:**
   Binary search se har step mein search space aadha ho jaata hai, aur loop khatam hone par `high + 1` seedha insert index de deta hai.