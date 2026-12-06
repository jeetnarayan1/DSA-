## Set Matrix Zeroes (In-Place)

- **Trigger (Pehchan):**
  2D matrix mein jahan bhi `0` mile, uski poori row
  aur poora column `0` karna ho—woh bhi bina extra
  row/column arrays ke -> **First Row & First Column
  as Markers** (pehle row aur pehle column ko
  zero-marking flag ki tarah use karna, aur first
  column ke overlap ko alag flag se sambhalna).

- **Variables:**
  - `col`: first column ko zero karna hai ya nahi
    ye batane wala flag (`1` matlab abhi zero nahi
    karna, `0` matlab first column mein zero mila
    tha aur use zero karna hai).
  - `i`: current row index.
  - `j`: current column index.

- **Core Logic:**
  - Pehle traversal mein jahan bhi zero milta hai,
    uski row ka pehla cell marker ki tarah zero
    set karte hain; agar column pehla hai toh `col`
    flag zero karte hain, warna us column ka pehla
    cell marker ki tarah zero set karte hain.
- Andar ke block (first row aur first column ko
    chhodkar) mein har cell ko uske row marker aur
    column marker ke hisaab se zero update karte
    hain.
- Aakhir mein pehle row ke marker se first row aur
    `col` flag se first column ko zero karte hain,
    taaki pehle se set markers doosre cells ko
    galat zero na karein.

- **Edge Cases:**
  - First row ya first column mein pehle se zero ho
    -> markers aur `col` flag un rows/columns ko
    akhir mein properly zero kar dete hain.
  - Matrix mein koi zero na ho -> markers set nahi
    honge aur matrix waise hi rahegi.
  - `1x1` matrix -> `0` hone par `0` aur non-zero
    hone par wahi value rahegi.

- **Complexity:**
  Time: `O(m * n)` (matrix ke cells aur rows/columns
  par linear passes) | Space: `O(1)` (sirf `col` aur
  loop variables use hue hain, koi extra row/col
  array nahi bana)

### The "Why" Check
1. **Brute Force:**
   Jahan zero mile wahan turant row aur column ko
   zero karna (jo aage ke zeros ko kharab kar dega)
   ya alag `row` aur `col` boolean arrays banakar
   markers store karna (`O(m + n)` space).
2. **Bottleneck:**
   Alag marker arrays rakhne se extra memory lagti
   thi, aur first row/column ko marker banate waqt
   unke top-left corner ka overlap dhyan na dene
   par galat rows/columns zero ho jaate the.
3. **Optimization:**
   First row aur first column ko hi marker arrays
   ki tarah use karke aur `col` flag se overlap
   sambhalne se extra space `O(m + n)` se `O(1)` ho
   jaati hai.

---