## Range Sum Queries With Point Updates (Prefix Sum Array + Full Suffix Rebuild)

- **Trigger (Pehchan):**
  Array `arr` par **range-sum queries** (`query[0] == 1` -> `[l, r]`) ke saath-saath **point updates** (`query[0] != 1` -> `arr[index] = value`) bhi handle karne hon -> **Prefix Sum Array + Suffix Rebuild on Update** (note: zyada updates ke liye Fenwick Tree / Segment Tree better hota hai).

- **Variables:**
  - `n`: array `arr` ki length.
  - `prefix`: `int[n]` cumulative sum array jahan `prefix[i]` = `arr[0] + ... + arr[i]`.
  - `ans`: `ArrayList<Integer>` jisme har type-1 query ka range sum store hota hai.
  - `l`, `r`: 0-indexed range bounds (`query[1]`, `query[2]`).
  - `index`, `value`: update query ke target index aur nayi value.

- **Core Logic:**
  - **Intuition:** Initial prefix sum array se range queries `O(1)` mein nikal jaati hain, aur jab kisi index par value badalti hai toh uske aage ke prefix sums galat ho jaate hain—isliye `index` se `n - 1` tak `prefix` ko dobara build kiya gaya hai.
  - **Query (`query[0] == 1`):** `l > 0` ho toh `prefix[r] - prefix[l - 1]` aur `l == 0` ho toh `prefix[r]` `ans` mein add karte hain.
  - **Update (`else`):** `arr[index] = value` set karke `i = index` se `n - 1` tak `prefix[i]` ko `arr[i] + prefix[i - 1]` (ya `i == 0` par `arr[0]`) se rebuild karte hain.

- **Edge Cases:**
  - `index == 0` par update -> `if (i > 0)` guard `prefix[0] = arr[0]` ko safely handle karta hai.
  - Out-of-bounds `l`, `r`, ya `index` -> `ArrayIndexOutOfBoundsException` aa sakta hai.
  - Large sums -> `int` overflow ho sakta hai; safe side ke liye `long` use karein.

- **Time & Space Complexity:**
  Time: `O(N + Q * N)` worst case (initial build `O(N)` + har update par suffix rebuild `O(N)` + har query `O(1)`) | Space: `O(N + Q)` (`prefix` array + `ans` list)

### The "Why" Check
1. **Brute Force:**
   Har range query par `l` se `r` tak loop chala kar sum nikalna (`O(Q * N)`).
2. **Bottleneck:**
   Prefix sum use karne ke baad bhi har point update par `index` se `n - 1` tak poora `prefix` array dobara compute karna padta hai.
3. **Optimization:**
   Read-heavy queries ke liye prefix sum `O(1)` lookup deta hai; agar updates aur queries dono bahut zyada hon toh **Fenwick Tree (BIT)** ya **Segment Tree** se dono ko `O(log N)` kiya ja sakta hai.