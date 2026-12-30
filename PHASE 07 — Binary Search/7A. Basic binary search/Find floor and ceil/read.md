## Floor and Ceil in a Sorted Array (Binary Search)

- **Trigger (Pehchan):**
  **Sorted array** mein target `x` ke liye:
  - **Floor:** `x` se chhota ya barabar (`<= x`) **sabse bada** element ka index.
  - **Ceil:** `x` se bada ya barabar (`>= x`) **sabse chhota** element ka index.
  -> Dono mein **Binary Search (answer save karke boundary push karo)**.

- **Variables:**
  - `low` / `lo`, `hi`: current search range (`0` se `n - 1`).
  - `mid`: beech ka index (`low + (hi - low) / 2` overflow se bachata hai).
  - `indx`: ab tak ka best valid index (`-1` se start, agar koi na mile toh `-1`).

- **Core Logic:**
  - **Floor (`findFloor`) — right push:**
    - `arr[mid] > x` hai toh `mid` aur uske right sab bade hain -> left jao (`hi = mid - 1`).
    - `arr[mid] <= x` hai toh ye valid floor hai -> `indx = mid` save karo aur **right jao** (`low = mid + 1`) taaki isse bada valid element mile.
  - **Ceil (`findCeil`) — left push:**
    - `arr[mid] < x` (`x > arr[mid]`) hai toh `mid` aur uske left sab chhote hain -> right jao (`lo = mid + 1`).
    - `arr[mid] >= x` (`x <= arr[mid]`) hai toh ye valid ceil hai -> `indx = mid` save karo aur **left jao** (`hi = mid - 1`) taaki isse chhota valid element mile.
  - **Ek line mein farq:**
    - Floor mein valid match milne par **right** jaate hain (largest `<= x`).
    - Ceil mein valid match milne par **left** jaate hain (smallest `>= x`).

- **Edge Cases:**
  - `x` sabhi elements se chhota ho -> Floor `-1`, Ceil `0`.
  - `x` sabhi elements se bada ho -> Floor `n - 1`, Ceil `-1`.
  - `x` exact present ho (duplicates ke saath) -> Floor **last occurrence** deta hai, Ceil **first occurrence** deta hai.
  - Empty array (`n == 0`) -> loop nahi chalta, dono `-1` return karte hain.

- **Time & Space Complexity:**
  Time: `O(log N)` (dono methods) | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Poora array linear scan karke largest `<= x` (floor) aur smallest `>= x` (ceil) dhoondhna (`O(N)`).
2. **Bottleneck:**
   Array sorted hone ke bawajood har element ek-ek karke check ho raha tha.
3. **Optimization:**
   Binary search se har step mein search space aadha hota hai, aur valid candidate save karke sahi direction mein push karne se `O(log N)` mein exact floor/ceil mil jaata hai.