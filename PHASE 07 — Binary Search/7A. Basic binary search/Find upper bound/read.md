## Upper Bound in a Sorted Array (Binary Search)

- **Trigger (Pehchan):**
  **Sorted array** mein aisa **sabse pehla (smallest) index** dhoondhna ho jahan element `target` se **strictly bada** (`arr[i] > target`) ho (koi na mile toh `n` return karna ho) -> **Binary Search**.

- **Variables:**
  - `n`: array `arr` ki length.
  - `res`: ab tak mila hua best valid index (`n` se initialized — agar koi bada element na mile toh default answer).
  - `low`, `high`: current search range (`0` se `n - 1`).
  - `mid`: beech ka index (`low + (high - low) / 2` taaki integer overflow na ho).

- **Core Logic:**
  - **Strictly bada mila (`arr[mid] > target`):** Ye ek valid answer hai, par iske left mein isse bhi chhota index ho sakta hai jo `target` se bada ho. Isliye `res = mid` save karke `high = mid - 1` se left side check karte hain.
  - **Chhota ya barabar hai (`else`):** Agar `arr[mid] <= target` hai, toh `mid` aur uske left ke saare elements valid nahi hain. Isliye `low = mid + 1` karke right side mein jaate hain.
  - **Lower vs. Upper Bound ka farq:** Lower Bound mein `arr[mid] >= target` par left jaate hain; Upper Bound mein strictly `arr[mid] > target` par left jaate hain (barabar hone par bhi right jaate hain).

- **Edge Cases:**
  - `target` sabhi elements se bada ya barabar ho -> `if` kabhi nahi chalta aur default `n` return hota hai.
  - `target` sabhi elements se chhota ho -> `res` baar-baar left shift hokar `0` return karta hai.
  - Duplicates hon -> `<=` wala branch `target` ki saari copies ko skip karke uske **theek baad** wale pehle index par rukta hai.
  - Empty array (`n == 0`) -> loop nahi chalta aur `0` (`n`) return hota hai.

- **Time & Space Complexity:**
  Time: `O(log N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Index `0` se linear scan karke pehla element return karna jahan `arr[i] > target` ho (`O(N)`).
2. **Bottleneck:**
   Sorted array hone ke bawajood har element ek-ek karke check ho raha tha.
3. **Optimization:**
   Binary search se har step mein search space aadha ho jaata hai, aur `arr[mid] > target` par `high = mid - 1` rakhne se `O(log N)` mein hi leftmost strictly greater index mil jaata hai.