## Rotate Matrix by 180 Degrees (In-Place Pair Swapping)

- **Trigger (Pehchan):**
  Matrix ko in-place 180 degrees rotate karna ho ->
  **Opposite Mirror Cell Swapping** (har cell ko
  matrix ke exact opposite end ke mirror cell se swap
  karna taaki double-swap na ho).

- **Variables:**
  - `numOfTime`: upper half mein un rows ki limit
    jahan tak swap loop chalana hai (taaki neeche ki
    rows dobara swap hokar wapas na palat jaayein).
  - `i`: current row index jo upar se `numOfTime`
    tak chalta hai.
  - `limit`: current row mein kitne columns tak swap
    karna hai (odd row count wali middle row mein
    aadha hi chalate hain taaki center element ya
    pairs dobara na paltein).
  - `j`: current column index jo `0` se `limit` tak
    chalta hai.
  - `temp`: opposite cells swap karte waqt temporary
    storage variable.

- **Core Logic:**
  - 180-degree rotation ka matlab har position ke
    exact diametric opposite position (`bottom-right`
    se mirror ki tarah) par element le jaana hota
    hai.
- `numOfTime` aur `limit` isliye set karte hain
  taaki har opposite pair sirf ek baar swap ho—agar
  poore `m` aur `n` tak chala diya jaaye toh doosre
  aadhe hisse mein wahi pairs wapas swap hokar
  original matrix ban jaayegi.
- Har valid `(i, j)` cell ko uske opposite cell ke
  saath `temp` ki madad se swap karke poori matrix
  in-place 180 degrees rotate kar dete hain.

- **Edge Cases:**
  - Odd rows wali matrix (`m` odd) -> beech wali
    row (`i == numOfTime`) mein `limit` aadhha kar
    dete hain taaki us row ke left-right pairs ka
    dobara swap na ho.
  - `1x1` matrix -> loop nahi chalega (ya koi
    swap nahi hoga) aur wahi single element rahega.
  - Even vs. odd number of rows/columns -> opposite
    index mapping har dimension par symmetry ke
    saath kaam karti hai, bas double-swapping rokna
    zaroori hota hai.

- **Complexity:**
  Time: `O(m * n)` (har cell at most ek baar swap
  hota hai) | Space: `O(1)` (sirf `temp`, `limit`,
  `numOfTime`, aur loop variables use hue hain)

### The "Why" Check
1. **Brute Force:**
   Ek naya matrix banakar har cell ko uske exact
   opposite coordinate par copy karna (`O(m * n)`
   time aur `O(m * n)` space).
2. **Bottleneck:**
   Extra matrix banane se memory lagti thi, aur
   in-place karte waqt poore matrix par loop
   chalane se har swap undo hokar matrix wapas
   purani halat mein aa jaati thi.
3. **Optimization:**
   `numOfTime` aur `limit` se half-grid boundary
   fix karke opposite cells ko ek baar swap karne
   se extra space `O(1)` ho jaati hai aur double-swap
   bhi ruk jaata hai.

---