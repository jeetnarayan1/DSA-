## Lower Bound in a Sorted Array (Binary Search)

- **Trigger (Pehchan):**
  **Sorted array** mein aisa **sabse pehla (smallest) index** dhoondhna ho jahan `arr[i] >= target` ho (agar koi na mile toh `n` return karna ho) -> **Binary Search**.

- **Variables:**
  - `n`: array `arr` ki length.
  - `indx`: ab tak mila hua best valid index (`n` se initialized — agar kuch na mile toh default answer).
  - `low`, `high`: current search range (`0` se `n - 1`).
  - `mid`: beech ka index (`low + (high - low) / 2` taaki integer overflow na ho).

- **Core Logic:**
  - **Chhota hai toh right jao:** Agar `arr[mid] < target` hai, toh `mid` aur uske left ke saare elements chhote hain. Isliye `low = mid + 1` karke right side mein search karte hain.
  - **Bada ya barabar mila (`arr[mid] >= target`):** Ye ek valid answer hai, par iske left mein aur bhi chhota index ho sakta hai. Isliye `indx = mid` save karke `high = mid - 1` se left side check karte hain.
  - **Stop & Return:** Loop `low > high` par rukta hai aur `indx` mein hamesha pehla valid index (ya default `n`) bacha rehta hai.

- **Edge Cases:**
  - `target` sabhi elements se bada ho -> `else if` kabhi nahi chalta aur default `n` return hota hai.
  - `target` sabhi elements se chhota ho -> `indx` baar-baar left shift hokar `0` return karta hai.
  - Duplicates hon -> `>=` ki wajah se code pehle match par nahi rukta, balki leftmost occurrence pakadta hai.
  - Empty array (`n == 0`) -> loop nahi chalta aur `0` (`n`) return hota hai.

- **Time & Space Complexity:**
  Time: `O(log N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Index `0` se linear scan karke pehla element return karna jahan `arr[i] >= target` ho (`O(N)`).
2. **Bottleneck:**
   Sorted array hone ke bawajood har element ek-ek karke check ho raha tha.
3. **Optimization:**
   Binary search se har step mein search space aadha ho jaata hai, aur `arr[mid] >= target` par `high = mid - 1` rakhne se `O(log N)` mein hi leftmost valid index mil jaata hai.