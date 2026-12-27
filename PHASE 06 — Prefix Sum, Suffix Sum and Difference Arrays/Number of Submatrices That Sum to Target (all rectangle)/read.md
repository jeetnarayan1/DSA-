## Number of Submatrices That Sum to Target (Row Prefix Sum + Column Compression + HashMap)

- **Trigger (Pehchan):**
  2D matrix mein **exact sum `target`** wale saare **submatrices (rectangles)** ki count nikaalni ho (negative numbers bhi ho sakte hain) -> **Row Prefix Sum + Fix Two Columns (`c1`, `c2`) + 1D "Subarray Sum Equals K" (`HashMap`)**.

- **Variables:**
  - `rowPrefix[i][j]`: row `i` mein column `0` se `j` tak ka running sum.
  - `c1`, `c2`: current rectangle ki left aur right column boundaries.
  - `rowSum`: ek single `row` ke `[c1 .. c2]` column segment ka sum (`O(1)` mein subtraction se).
  - `currSum`: upar (`row = 0`) se current `row` tak ka running sum (column strip `[c1 .. c2]` ke andar).
  - `map`: `HashMap<Integer, Integer>` jo batata hai ki abhi tak kaunsa `currSum` **kitni baar** aaya hai (`0 -> 1` se initialized).

- **Core Logic:**
  - **Step 1 — Rows ko precompute karo (`rowPrefix`):**
    Har row ka prefix sum bana lete hain, taaki kisi bhi row mein column `c1` se `c2` tak ka sum ek subtraction se `O(1)` mein mil jaye:
    `rowPrefix[row][c2] - (c1 > 0 ? rowPrefix[row][c1 - 1] : 0)`.
  - **Step 2 — 2D problem ko 1D mein convert karo (`c1`, `c2` fix karke):**
    Left column `c1` aur right column `c2` fix kar dene par har row ek single number (`rowSum`) ban jaati hai. Ab poori column strip ek 1D array ban gayi hai, aur humein bas usme **sum == target** wale subarrays count karne hain.
  - **Step 3 — 1D Subarray Sum Equals K (`HashMap`):**
    `row = 0` se `n - 1` tak `currSum += rowSum` karte hain. Agar `currSum - target` map mein pehle `f` baar aa chuka hai, toh iska matlab current row par khatam hone wale `f` valid submatrices mil gaye—isliye `res += map.getOrDefault(currSum - target, 0)` karte hain.
  - **Kyun `map.put(0, 1)` aur har `(c1, c2)` ke liye naya `map`:**
    `0 -> 1` se woh submatrices bhi count ho jaate hain jo bilkul `row = 0` se start hote hain (`currSum == target`). Aur har naye `(c1, c2)` pair par fresh `map` banana zaroori hai taaki pichle column strip ke sums mix na hon.

- **Edge Cases:**
  - `c1 == 0`: ternary `(c1 > 0 ? rowPrefix[row][c1 - 1] : 0)` out-of-bounds exception se bachata hai.
  - Negative numbers / zeros: `HashMap` prefix-sum trick negative values par bhi bilkul sahi kaam karta hai (sliding window fail hota).
  - `1 × 1` submatrices: jab `c1 == c2` hota hai, toh single cells bhi naturally count ho jaate hain.

- **Time & Space Complexity:**
  Time: `O(M^2 * N)` (`N` rows, `M` cols — column pairs `M^2` aur har pair ke liye `O(N)` row scan) | Space: `O(N * M)` (`rowPrefix` ke liye; `map` max `O(N)` per pair)

### The "Why" Check
1. **Brute Force:**
   Saare possible `(r1, c1, r2, c2)` rectangles pick karke har ek ka sum alag se calculate karna (`O(N^3 * M^3)`).
2. **Bottleneck:**
   Har rectangle ke liye andar ke elements baar-baar jodne padte the, aur top/bottom rows (`r1`, `r2`) par extra `O(N^2)` loop lagta tha.
3. **Optimization:**
   `rowPrefix` se row-segment sum `O(1)` mein nikla, aur `(c1, c2)` fix karke 2D problem ko 1D `Subarray Sum Equals K` mein tod diya—jisse `HashMap` ke saath top/bottom row ke `O(N^2)` loop ki jagah sirf `O(N)` lagta hai.