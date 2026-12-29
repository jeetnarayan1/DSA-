## Last Occurrence in a Sorted Array (Modified Binary Search)

- **Trigger (Pehchan):**
  **Sorted array** mein target `k` ka **aakhiri (rightmost / largest index)** occurrence dhoondhna ho (duplicates allowed hain) -> **Binary Search (match milne par right side mein search continue karo)**.

- **Variables:**
  - `low`, `high`: current search range ki boundaries (`0` se `n - 1`).
  - `mid`: beech ka index (`low + (high - low) / 2` taaki integer overflow na ho).
  - `indx`: ab tak mila hua sabse right valid index (`-1` se initialized).

- **Core Logic:**
  - **Normal binary search:**
    Agar `arr[mid] < k` ho toh target right mein hoga (`low = mid + 1`), aur agar `arr[mid] > k` ho toh target left mein hoga (`high = mid - 1`).
  - **Match milne par rukte nahi hain (`else`):**
    Normal binary search mein `arr[mid] == k` par turant `return` kar dete hain, par yahan right mein aur duplicates ho sakte hain.
    Isliye `indx = mid` save karke `low = mid + 1` kar dete hain—taaki check kar sakein ki iske right mein koi aur `k` toh nahi hai.
  - **First vs. Last ka farq:**
    First occurrence mein match milne par **left** jaate hain (`high = mid - 1`); yahan last occurrence ke liye **right** jaate hain (`low = mid + 1`).
  - **Stop & Return:**
    Jab `low > high` ho jaata hai tab loop rukta hai, aur `indx` mein rightmost occurrence (ya na milne par `-1`) bacha rehta hai.

- **Edge Cases:**
  - `k` array mein na ho -> `else` kabhi nahi chalta aur `-1` return hota hai.
  - Saare elements `k` ke barabar hon -> `low` baar-baar right jaakar `n - 1` par rukta hai.
  - Empty array (`n == 0`) -> `low = 0, high = -1` hone se loop nahi chalta aur `-1` return hota hai.

- **Time & Space Complexity:**
  Time: `O(log N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Last index `n - 1` se peeche ki taraf linear scan karke pehla `arr[i] == k` return karna (`O(N)`).
2. **Bottleneck:**
   Sorted array hone ka fayda nahi uth raha tha; har element ek-ek karke check ho raha tha.
3. **Optimization:**
   Binary search se har step mein search space aadha ho jaata hai, aur match milne ke baad `low = mid + 1` rakhne se `O(log N)` mein hi rightmost index mil jaata hai.