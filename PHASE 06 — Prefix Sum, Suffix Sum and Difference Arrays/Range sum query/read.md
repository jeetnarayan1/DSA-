## Range Sum Queries (Prefix Sum Array — Optimized)

- **Trigger (Pehchan):**
  Array `arr` par multiple **range-sum queries `[start, end]`** (1-indexed) ke answers fast chahiye -> **Prefix Sum Array (`temp`) + Subtraction Formula**.

- **Variables:**
  - `n`: input array `arr` ki length.
  - `ans`: `ArrayList<Integer>` jisme har query ka sum store hota hai.
  - `temp`: `int[n]` prefix sum array jahan `temp[i]` = `arr[0] + ... + arr[i]`.
  - `start`, `end`: current query ke 1-indexed start aur end bounds (`queries[i][0]`, `queries[i][1]`).

- **Core Logic:**
  - **Intuition:** Har query ke liye `start - 1` se `end - 1` tak dobara jodne ke bajay pehle ek cumulative sum array `temp` bana lo; phir kisi bhi range ka sum do prefix values ke difference se `O(1)` mein nikal jaata hai.
  - **Precompute:** `temp[0] = arr[0]` set karke `i = 1` se `n - 1` tak `temp[i] = arr[i] + temp[i - 1]` bharte hain.
  - **Query Lookup:** `start == 1` ho toh `temp[end - 1]` (kyunki pehle koi element nahi hai); warna `temp[end - 1] - temp[start - 2]` se `start - 1` se `end - 1` ka sum `ans` mein add karte hain.

- **Edge Cases:**
  - `start == 1`: `start - 2` negative (`-1`) ho jaata, isliye `if (start == 1)` guard zaroori hai.
  - `arr.length == 0` ya out-of-bounds `queries`: `ArrayIndexOutOfBoundsException` aa sakta hai.
  - Bade sums: `int` overflow ho sakta hai; safe side ke liye `long` / `ArrayList<Long>` use karein.

- **Time & Space Complexity:**
  Time: `O(N + Q)` | Space: `O(N + Q)` (`temp` array + `ans` list)

### The "Why" Check
1. **Brute Force:**
   Har query `[start, end]` ke liye loop chala kar elements ka sum nikalna (`O(Q * N)`).
2. **Bottleneck:**
   Overlapping ranges ke elements baar-baar add ho rahe the.
3. **Optimization:**
   `temp` prefix array precompute karke har query ko `O(1)` mein answer kar diya.