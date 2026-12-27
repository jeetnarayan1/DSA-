## Maximum Sum Rectangle in 2D Matrix (Column Compression + Kadane's Algorithm)

- **Trigger (Pehchan):**
  2D matrix mein kisi bhi size ke **submatrix (rectangle) ka maximum sum** nikaalna ho (negative numbers bhi ho sakte hain) -> **Fix Two Columns (`left`, `right`) + Row Compression (`temp[]`) + 1D Kadane's Algorithm**.

- **Variables:**
  - `R`, `C`: matrix ke total rows aur columns.
  - `left`, `right`: current rectangle ki left aur right column boundaries.
  - `temp[R]`: har row ke `[left .. right]` column segment ka running sum store karne wala 1D array.
  - `maxSum`: poore matrix mein ab tak mila maximum rectangle sum (`Integer.MIN_VALUE` se start).
  - `currentMax`: current `temp[]` array par Kadane's Algorithm se nikla best top-to-bottom sum.

- **Core Logic:**
  - **2D ko 1D mein todna:**
    `left` aur `right` column fix kar dene par har row ek single number (`temp[row]`) ban jaati hai. Ab best rectangle dhoondhna bas is 1D array `temp` mein **Maximum Subarray Sum** (Kadane's) nikaalne jaisa ban jaata hai.
  - **Running sum reuse (`temp[row] += mat[row][right]`):**
    Har naye `left` ke liye `temp` ko `0` se reset karte hain. Jaise-jaise `right` ek step aage badhta hai, har row mein sirf naye column `mat[row][right]` ki value add kar dete hain—poora `[left .. right]` dobara jodne ki zaroorat nahi padti.
  - **Kadane's ka kaam (`kadane(temp)`):**
    `temp` par Kadane's Algorithm automatically best `top` aur `bottom` row pick karke `currentMax` de deta hai, aur hum `maxSum` ko usse update kar lete hain.

- **Edge Cases:**
  - Saare elements negative hon -> `maxSum` ko `Integer.MIN_VALUE` aur Kadane's ke `maxSoFar`/`currSum` ko `arr[0]` se initialize karne ki wajah se sabse kam negative element (single cell) sahi return hota hai.
  - `1 × 1` matrix -> dono loops ek baar chalte hain aur wahi single element return hota hai.
  - `Arrays.fill(temp, 0)` zaroori hai -> har naye `left` column ke liye purane `left` ke sums reset karne padte hain.

- **Time & Space Complexity:**
  Time: `O(C^2 * R)` (column pairs `C^2`, aur har pair par `O(R)` row sum + Kadane's) | Space: `O(R)` (`temp` array ke liye)

### The "Why" Check
1. **Brute Force:**
   Saare possible `(top, left, bottom, right)` rectangles pick karke unke andar ke elements ka sum alag se calculate karna (`O(R^3 * C^3)`).
2. **Bottleneck:**
   Ek hi cell baar-baar alag rectangles ke sum mein add ho raha tha, aur `top`/`bottom` pairs par extra `O(R^2)` loop lag raha tha.
3. **Optimization:**
   Running `temp[]` array se `[left .. right]` compression `O(R)` mein ho jaata hai, aur Kadane's Algorithm `top`/`bottom` rows ke `O(R^2)` search ko `O(R)` mein nipta deta hai.