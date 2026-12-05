## Rotate Matrix Anti-Clockwise (90 Degrees Counter-Clockwise)

- **Trigger (Pehchan):**
  Square matrix ko in-place 90 degrees anti-clockwise
  (counter-clockwise) rotate karna ho -> **Row
  Reversal + Matrix Transpose** (har row ko reverse
  karne ke baad transpose karne se 90-degree
  anti-clockwise rotation milta hai).

- **Variables:**
  - `i`: current row index jo upar se neeche rows
    par chalta hai.
  - `j`: row reversal mein left pointer, aur
    transpose karte waqt upper/lower triangle ke
    column index ko darshata hai.
  - `k`: row reversal mein right pointer jo aakhir
    se andar ki taraf aata hai.
  - `temp`: values ko swap karte waqt temporary
    storage variable.

- **Core Logic:**
  - Pehle har row ke elements ko `j` aur `k` se
    reverse karte hain taaki row ka right hissa left
    mein aa jaaye.
- Uske baad transpose karne ke liye diagonal ke
    ek taraf ke elements (`j < i` wale cells) ko
    opposite coordinates ke saath swap karte hain,
    jisse poori matrix bina kisi extra array ke
    90 degrees anti-clockwise rotate ho jaati hai.
- Dono passes ke baad matrix apne rotated state
  mein in-place update ho jaati hai.

- **Edge Cases:**
  - `1x1` matrix -> na reversal mein kuch badlega aur
    na transpose mein, wahi element rahega.
  - `2x2` matrix -> pehle rows reverse hongi aur
    phir non-diagonal pair swap hokar exact 90-degree
    anti-clockwise position banegi.
  - Non-square matrix -> ye in-place swap logic
    square matrix (`m == n`) ke liye bana hai,
    non-square par index/dimension mismatch aa
    sakta hai.

- **Complexity:**
  Time: `O(N^2)` (har row ka reversal aur transpose
  swapping `N * N` cells mein simta rehta hai) |
  Space: `O(1)` (sirf `temp` aur pointer variables
  use hue hain, koi extra matrix nahi bana)

### The "Why" Check
1. **Brute Force:**
   Ek naya matrix banakar har cell `(row, col)` ko
   90-degree anti-clockwise formula ke hisaab se
   nayi jagah copy karna (`O(N^2)` time aur `O(N^2)`
   space).
2. **Bottleneck:**
   Naya matrix banane se extra `O(N^2)` memory lagti
   thi, aur directly 4-way cycle likhne mein index
   mapping ki galtiyan aasan hoti hain.
3. **Optimization:**
   Row reversal aur transpose ko alag-alag simple
   swaps mein tod dene se extra space `O(1)` ho jaata
   hai aur rotation ka logic samajhne aur likhne mein
   kaafi saaf rehta hai.

---