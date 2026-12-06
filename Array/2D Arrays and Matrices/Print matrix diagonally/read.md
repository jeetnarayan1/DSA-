## Diagonal Traversal of a Square Matrix

- **Trigger (Pehchan):**
  Square matrix ke elements ko anti-diagonals
  (jahan `row + col` ka sum constant `d` rehta hai)
  ke hisaab se diagonal-by-diagonal traverse karna
  ho -> **Constant Diagonal Sum (`d = row + col`)
  Grouping**.

- **Variables:**
  - `ans`: diagonal order mein collect kiye gaye
    elements ki list.
  - `d`: current diagonal ki index / constant
    `row + col` sum (`0` se `2 * m - 2` tak).
  - `startRow`: current diagonal `d` ke liye valid
    shuruwaati row index.
  - `endRow`: current diagonal `d` ke liye valid
    aakhiri row index.
  - `row`: current diagonal ke andar move karne
    wala row index.
  - `col`: `d - row` se nikalne wala corresponding
    column index (taaki `row + col == d` bana rahe).

- **Core Logic:**
  - Ek hi diagonal par aane wale sabhi cells ke
    `row` aur `col` ka sum ek hi number `d` hota
    hai, isliye `d` ko diagonal number maankar har
    diagonal ke elements ek saath nikalte hain.
- `startRow` aur `endRow` se us diagonal ki valid
    row limits nikalte hain taaki row ya column
    matrix ke bahar na jaayein; phir har `row` ke
    saath `col = d - row` nikal kar element `ans`
    mein add karte hain.
- Sabhi diagonals cover hone ke baad `ans` list
    return kar dete hain.

- **Edge Cases:**
  - `1x1` matrix -> `d` sirf `0` chalega aur wahi
    single element `ans` mein return hoga.
  - Shuruwaati (`d < m`) aur aakhiri (`d >= m`)
    diagonals -> `startRow` aur `endRow` ki boundaries
    chhote-bade diagonals ki length apne aap adjust
    kar leti hain.
  - Non-square matrix -> ye formula square (`m x m`)
    matrix ke liye set hai, non-square mein `m` ke
    bajaye `n` ki column limit bhi dhyan rakhni
    padti hai.

- **Complexity:**
  Time: `O(m^2)` (square matrix ke sabhi `m * m`
  cells ek-ek baar visit hote hain) | Space: `O(1)`
  (output list ke alawa auxiliary variables constant
  hain)

### The "Why" Check
1. **Brute Force:**
   Har cell `(row, col)` par alag-alag coordinate
   offset ya extra list-of-lists banakar diagonals
   alag se group karna.
2. **Bottleneck:**
   Bina `row + col` sum property ka use kiye
   diagonals ke start/end points aur bounds nikalna
   zyada uljha hua aur extra storage wala ho sakta
   tha.
3. **Optimization:**
   `d = row + col` relationship aur `startRow`–`endRow`
   bounds se har diagonal ke elements seedha `ans`
   mein aate jaate hain, jisse time `O(m^2)` aur
   auxiliary space `O(1)` rehti hai.

---