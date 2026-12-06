## Median in a Row-Wise Sorted Matrix

- **Trigger (Pehchan):**
  Row-wise sorted matrix ka median nikalna ho ->
  **Flatten, Sort & Middle Index Pick** (saare
  elements ko ek list mein ikattha karke sort karna
  aur beech ka element uthana).

- **Variables:**
  - `list`: matrix ke sabhi elements ko collect
    karne aur sort karne ke liye list.
  - `i`: current row index.
  - `j`: current column index.
  - `mid`: sorted list ke middle element ka index.

- **Core Logic:**
  - Matrix ki har row aur column se guzar kar saare
    elements `list` mein daal dete hain.
- Poori list ko ascending order mein sort karte
    hain taaki sabhi elements ek ordered sequence
    mein aa jaayein.
- `mid` index par maujood element ko median ke
    roop mein return kar dete hain.

- **Edge Cases:**
  - `1x1` matrix -> `list` mein ek hi element hoga
    aur `mid` `0` aakar wahi value return hogi.
  - Duplicate values matrix mein hon -> sorting ke
    baad bhi sahi middle position preserve rehti hai.
  - Negative ya zero values hon -> sorting unhe bhi
    sahi order mein rakh degi.

- **Complexity:**
  Time: `O((m * n) log(m * n))` (sorting `m * n`
  elements dominate karti hai) | Space: `O(m * n)`
  (`list` mein sabhi elements store karne ke liye)

### The "Why" Check
1. **Brute Force / Direct Approach:**
   Saare elements ko ek list mein copy karke sort
   karna aur middle element nikalna (`O((m * n) log(m * n))`
   time, `O(m * n)` space).
2. **Bottleneck:**
   Har row ke already sorted hone ka faayda nahi
   uthaaya gaya, aur poore elements sort karne se
   time aur extra list space dono lagti hain.
3. **Optimization:**
   Agar matrix dimensions ke hisaab se answer range
   par binary search + upper-bound count lagaya
   jaaye, toh bina sorting ke `O(m * log(max - min) * log n)`
   jaisi faster approach mein median nikala ja sakta
   hai (jabki yahan seedha sort-and-pick kiya gaya
   hai).

---