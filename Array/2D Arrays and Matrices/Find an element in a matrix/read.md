## Search in a 2D Matrix (Brute Force)

- **Trigger (Pehchan):**
  Kisi bhi 2D matrix (bina kisi sorted order ki
  guarantee ke) mein target element exist karta hai ya
  nahi ye check karna ho -> **Linear Scan / Brute
  Force Matrix Traversal**.

- **Variables:**
  - `i`: current row index jo upar se neeche row by
    row move karta hai.
  - `j`: current column index jo ek row ke andar
    left se right har cell check karta hai.

- **Core Logic:**
  - Matrix ke kisi bhi order mein hone ka faayda
    nahi uthaya ja sakta, isliye har row aur uske har
    column ke cell ko ek-ek karke check karte hain.
- Jahan bhi current cell target ke barabar milta
    hai, wahin se turant `true` return kar dete hain.
- Poore matrix mein koi match na mile toh aakhir
    mein `false` return karte hain.

- **Edge Cases:**
  - Target matrix mein bilkul na ho -> saare cells
    check karne ke baad `false` return hoga.
  - Target pehle hi cell mein ho -> pehle iteration
    mein hi `true` return hokar time bacha lega.
  - Matrix `1x1` ho -> single cell check karke `true`
    ya `false` dega.

- **Complexity:**
  Time: `O(n * m)` (worst case mein poore `n` rows
  aur `m` columns ke sabhi cells scan honge) | Space:
  `O(1)` (sirf `i` aur `j` loop variables use hue
  hain)

### The "Why" Check
1. **Brute Force:**
   Yahi seedha brute-force scan hai jisme har cell
   ko target se compare kiya jata hai.
2. **Bottleneck:**
   Agar matrix sorted ho (row-wise, column-wise, ya
   globally sorted), toh is approach mein un
   properties ka use na hone se aise cells bhi check
   hote hain jo guaranteed answer nahi ho sakte.
3. **Optimization:**
   Matrix sorted ho toh **Staircase Search**
   (`O(n + m)`) ya **Binary Search on Virtual 1D**
   (`O(log(n * m))`) use karke unnecessary cells
   skip kiye ja sakte hain.

---