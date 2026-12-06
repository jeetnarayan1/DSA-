## Search in a Row-Wise and Column-Wise Sorted Matrix

- **Trigger (Pehchan):**
  Aisi 2D matrix mein target element dhundhna ho
  jiski har row sorted ho aur har column bhi sorted
  ho -> **Staircase Search** (top-right corner se
  start karke ek direction mein bada aur doosri
  direction mein chhota movement lena).

- **Variables:**
  - `i`: current row pointer (top-right corner se
    `0` se start hota hai aur neeche jaata hai).
  - `j`: current column pointer (top-right corner se
    last column se start hota hai aur left jaata hai).

- **Core Logic:**
  - Top-right corner (`i = 0`, `j = last column`) se
    shuru karte hain kyunki yahan se left jaane par
    values ghatti hain aur neeche jaane par badhti
    hain—isliye har step par ek clear direction milti
    hai.
- Jab current cell target se chhota ho, toh values
    badhane ke liye neeche (`i++`) jaate hain; jab
    current cell target se bada ho, toh values kam
    karne ke liye left (`j--`) jaate hain; match
    milne par `true` return karte hain.
- Agar boundary se bahar nikal jaayein (`i` neeche ya
    `j` left cross kar jaaye) toh target matrix mein
    nahi hai aur `false` return karte hain.

- **Edge Cases:**
  - Target sabse chhote element se bhi chhota ya sabse
    bade element se bhi bada ho -> `j` ya `i` boundary
    cross karke loop khatam hoga aur `false` return
    hoga.
  - Matrix mein sirf `1x1` element ho -> single comparison
    mein `true` ya `false` decide ho jayega.
  - Target multiple baar aata ho -> pehla match milte
    hi `true` return ho jayega.

- **Complexity:**
  Time: `O(m + n)` (har step mein ya toh row badhti
  hai ya column ghatta hai, max `m + n` steps) |
  Space: `O(1)` (sirf `i` aur `j` pointers use hue
  hain)

### The "Why" Check
1. **Brute Force:**
   Poore 2D matrix ke har row aur column ke har
   cell ko linear scan karke target check karna
   (`O(m * n)`).
2. **Bottleneck:**
   Matrix ki row-wise aur column-wise sorted
   property ka use na hone se aise cells bhi check
   ho rahe tha jo guaranteed target se bade ya chhote
   the.
3. **Optimization:**
   Top-right corner se staircase elimination karne
   par har comparison mein ek poori row ya column
   discard ho jaati hai, jisse search `O(m * n)` se
   `O(m + n)` mein aa jaati hai.

---