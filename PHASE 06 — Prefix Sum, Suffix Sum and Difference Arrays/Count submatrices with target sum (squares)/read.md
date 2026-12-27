## Count Square Submatrices With Sum X (Row Prefix Sum + Vertical Sliding Window)

- **Trigger (Pehchan):**
  2D matrix mein **exact sum `x`** wale saare **square submatrices** ki count nikaalni ho -> **Row-wise Prefix Sum + Vertical Sliding Window**.

- **Variables:**
  - `rowPrefix[i][j]`: row `i` mein column `0` se `j` tak ka running sum.
  - `size`: current square ki side length (`1` se `min(n, m)` tak).
  - `i`, `j`: current square ke left aur right columns (`j = i + size - 1`).
  - `sum`: current `size × size` square ka total sum (jo upar se neeche slide hota hai).

- **Core Logic:**
  - **Step 1 — Rows ko precompute karo:** `rowPrefix` banne ke baad kisi bhi row ke `[i..j]` column segment ka sum ek subtraction se `O(1)` mein mil jaata hai (`rowPrefix[row][j] - (i > 0 ? rowPrefix[row][i - 1] : 0)`).
  - **Step 2 — Width fix karo (`size`, `i`, `j`):** Ek fixed `size` aur column strip `[i..j]` choose karte hain. Pehle upar ki `size - 1` rows ka sum jodne se window lagbhag ready ho jaati hai.
  - **Step 3 — Neeche slide karo (`row`):** Har step par nayi bottom row jodo (ab poora `size × size` square ready hai), `sum == x` check karke `res++` karo, aur sabse upar wali row (`row - size + 1`) minus kar do taaki agla square 1 step neeche shift ho jaye.

- **Edge Cases:**
  - `i == 0` (square pehle column se start ho) -> ternary `(i > 0 ? rowPrefix[row][i - 1] : 0)` out-of-bounds se bachata hai.
  - Rectangular matrix (`n != m`) -> `maxSize = Math.min(n, m)` zaroori hai taaki square boundary se bahar na jaye.
  - Negative numbers / zeros in `mat` -> fixed-size sliding window (+ add, - remove) negative values par bhi bilkul sahi kaam karta hai.

- **Time & Space Complexity:**
  Time: `O(min(N, M) * N * M)` (square matrix par `O(N^3)`) | Space: `O(N * M)` (`rowPrefix` ke liye)

### The "Why" Check
1. **Brute Force:**
   Har possible square ke andar do nested loops chala kar saare elements jodna (`O(N^5)`).
2. **Bottleneck:**
   Har square ka sum zero se dobara calculate karne mein overlapping rows aur columns baar-baar add ho rahe the.
3. **Optimization:**
   `rowPrefix` se har row-strip ka sum `O(1)` mein nikla, aur vertical sliding window se har agle square ka sum sirf 1 row add aur 1 row remove karke mil gaya (ise full 2D Prefix Sum se `O(N^3)` constant-factor faster bhi kiya ja sakta hai).