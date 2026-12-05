## Transpose of a Matrix

- **Trigger (Pehchan):**
  Kisi 2D matrix ke rows aur columns ko swap karke
  uska transpose nikalna ho (dimensions `m x n` se
  `n x m` ho jayein) -> **Index Coordinate Flip**
  (har cell `(row, col)` ko `(col, row)` position par
  rakhna).

- **Variables:**
  - `ans`: naya transpose matrix jiska size flipped
    dimensions ke hisaab se banaya jaata hai.
  - `i`: original matrix ki current row index.
  - `j`: original matrix ki current column index.

- **Core Logic:**
  - Original matrix ki har row ke har cell ko uske
    flipped coordinates par `ans` mein daalte hain,
    taaki pehli row ki values pehla column ban jaayein
    aur aise hi har row column mein badal jaaye.
- Non-square matrix hone par bhi naya size flip
  hoke fit baith jaata hai, isliye ek hi rule se
  har dimension ka transpose mil jaata hai.
- Saare cells transfer hone ke baad `ans` return
  kar dete hain.

- **Edge Cases:**
  - Non-square matrix (jaise `2 x 3` ya `3 x 2`) ->
    `ans` ke dimensions flip hokar `3 x 2` ya `2 x 3`
    ban jaate hain, koi bound error nahi aata.
  - Single-row (`1 x n`) ya single-column (`m x 1`)
    matrix -> row aur column swap hokar seedha
    column ya row matrix ban jaata hai.
  - `1x1` matrix -> wahi single element transpose
    mein bhi return hoga.

- **Complexity:**
  Time: `O(m * n)` (matrix ke har cell ko ek baar
  read aur `ans` mein write kiya jaata hai) | Space:
  `O(m * n)` (`ans` output matrix ke liye)

### The "Why" Check
1. **Brute Force:**
   Transpose ki definition ke mutabik har `(row, col)`
   ko `(col, row)` par copy karna—yahi seedha aur
   zaroori traversal hai kyunki har cell ka naya
   sthaan alag hota hai.
2. **Bottleneck:**
   Square matrix ke liye in-place swap ho sakta
   hai, par general (`m x n`) matrix mein dimensions
   badalne ke kaaran bina naye structure ke har cell
   ki jagah surakshit rakhna mushkil hota hai.
3. **Optimization:**
   Naye `ans` matrix mein seedha flipped indices par
   values rakhne se square aur non-square dono
   matrices ek hi saaf flow mein handle ho jaate hain.

---