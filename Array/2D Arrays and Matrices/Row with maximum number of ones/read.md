## Row with Max 1s

- **Trigger (Pehchan):**
  Aisi binary 2D matrix (jisme har row sorted ho,
  pehle `0`s aur phir `1`s) mein wo row index dhundhna
  ho jisme sabse zyada `1`s hon -> **Top-Right
  Staircase Elimination** (ek baar kisi row ke `1`s
  dekh liye toh neeche ki rows tabhi better hongi
  jab wo aur left tak `1`s rakhti hon).

- **Variables:**
  - `maxRow`: ab tak sabse zyada `1`s wali row ka index
    (koi `1` na mile toh `-1`).
  - `i`: current row pointer (top row `0` se neeche
    jaata hai).
  - `j`: current column pointer (rightmost column se
    left jaata hai taaki aur zyada `1`s wali position
    check ho sake).

- **Core Logic:**
  - Pehli row ke rightmost column se start karte hain;
    agar current cell `0` hai toh is row mein aage
    left jaane par bhi `0` hi milenge, isliye agli
    row (`i++`) par chale jaate hain.
- Agar current cell `1` hai toh ye row ab tak ka
    best candidate hai, isliye `maxRow` ko current row
    par set karte hain aur left (`j--`) jaate hain
    taaki dekhein ki koi row isse bhi zyada `1`s
    (aur left mein `1`) rakhti hai ya nahi.
- Har row mein pehle se dekhe gaye `j` ke left hi
    check karne se dobara `1`s ginne ki zaroorat
    nahi padti, aur loop khatam hone par `maxRow`
    return kar dete hain.

- **Edge Cases:**
  - Poore matrix mein ek bhi `1` na ho (saare `0`s
    hon) -> `maxRow` `-1` hi rahega aur `-1` return
    hoga.
  - Do ya zyada rows mein barabar maximum `1`s hon ->
    jo row pehle us maximum `1`s count (sabse left
    `1`) tak pahunchti hai, wahi `maxRow` mein bani
    rehti hai.
  - Matrix `1x1` ho -> `1` hone par `0` aur `0` hone
    par `-1` return hoga.

- **Complexity:**
  Time: `O(m + n)` (`i` max `m` baar badhta hai aur
  `j` max `n` baar ghatta hai) | Space: `O(1)` (sirf
  `maxRow`, `i`, aur `j` variables use hue hain)

### The "Why" Check
1. **Brute Force:**
   Har row mein linear scan ya binary search se `1`s
   ki count nikalna aur maximum row track karna
   (`O(m * n)` ya `O(m * log n)`).
2. **Bottleneck:**
   Har row ko shuru ya aakhir se dobara scan karne
   par un columns ko bhi check kiya ja raha tha
   jahan pichhli row mein `1` mil chuka tha.
3. **Optimization:**
   Top-right se `j` ko sirf left (`j--`) le jaane
   aur `0` milne par `i` ko neeche (`i++`) badhane se
   har cell at most ek baar visit hota hai, jisse
   time `O(m + n)` aur space `O(1)` ho jata hai.

---