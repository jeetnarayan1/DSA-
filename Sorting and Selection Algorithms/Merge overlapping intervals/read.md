## Merge Overlapping Intervals

- **Trigger (Pehchan):**
  Intervals ki list/2D array mein aapas mein overlap
  karne wale intervals ko merge karke non-overlapping
  intervals ki sorted list banani ho -> **Sort by
  Start + Greedy Range Expansion** (`start` ke
  hisaab se sort karke har interval ki `end` limit
  ko aage badhte overlapping intervals ke `end`
  se expand karna).

- **Variables:**
  - `n`: total intervals ki count (`arr.length`).
  - `res`: final merged non-overlapping intervals
    ki list.
  - `i`: current base interval ka index.
  - `start`: current merged interval ka shuruwaati
    point (`arr[i][0]`).
  - `end`: current merged interval ka aakhiri
    point, jo overlap milne par expand hota hai.
  - `j`: `i + 1` se aage ke intervals ko scan
    karne wala pointer taaki overlap check ho sake.
  - `interval`: `[start, end]` ko store karke `res`
    mein add karne wali temporary list.

- **Core Logic:**
  - Pehle intervals ko unke start time (`a[0]`) ke
    mutabik ascending order mein sort karte hain
    taaki overlapping intervals aas-paas aa jaayein.
  - Har `i` ke liye agar `res` khali nahi hai aur
    current interval ka `end` pehle se `res` ke
    aakhiri merged interval ke `end` se chhota ya
    barabar hai, toh ye interval pehle hi kisi bade
    merged interval ke andar samaya hua hai—isliye
    `continue` karke skip kar dete hain.
  - Warna `j = i + 1` se aage dekhte hain: jab tak
    `arr[j][0] <= end` hai, overlap hai aur `end`
    ko `Math.max(end, arr[j][1])` se update karte
    hain; jaise hi `arr[j][0] > end` mile, aage
    sorted order ki wajah se aur overlap nahi
    milega aur loop `break` ho jaata hai.
  - Final `[start, end]` ko `interval` mein daal kar
    `res` mein add kar dete hain.

- **Edge Cases:**
  - Ek interval doosre interval ke poori tarah
    andar ho (nested interval) -> `Math.max` aur
    `res` ke last `end` check se outer boundary
    sahi bani rehti hai.
  - Intervals boundary par touch karte hon (`a.end == b.start`) -> `arr[j][0] <= end` condition
    unhe overlapping maankar merge kar deti hai.
  - Koi bhi interval overlap na kare -> har interval
    alag-alag `[start, end]` ke roop mein `res`
    mein add hoga.

- **Complexity:**
  Time: `O(N log N + N^2)` in worst case (`Arrays.sort`
  mein `O(N log N)` aur nested `j` scan se `O(N^2)`
  ja sakta hai; single-pass merge se isse `O(N log N)`
  kiya ja sakta hai) | Space: `O(N)` (`res` output
  list ke alawa sorting/temporary lists),              O(2N) hoga

### The "Why" Check
1. **Brute Force:**
   Har interval ko baaki sabhi intervals ke saath
   compare karke overlap pairs dhoondhna aur merge
   karte rehna (`O(N^2)` ya usse bhi zyada).
2. **Bottleneck:**
   Unsorted intervals mein overlaps bikhre hote
   hain, aur baar-baar inner `j` loop chalane se
   unhi intervals ko dobara check karna padta hai.
3. **Optimization:**
   Start time se sort karne par overlaps continuous
   block mein aate hain, aur aage single-pass mein
   `res` ke last interval ke `end` se compare karke
   merge karne se `O(N^2)` scan bhi `O(N)` pass mein
   simat jaata hai.

---

## Merge Overlapping Intervals (Single-Pass Optimal)

- **Trigger (Pehchan):**
  Intervals ki 2D array mein overlap karne wale
  intervals ko ek single pass mein merge karke
  non-overlapping intervals ki list banani ho ->
  **Sort by Start + Single-Pass Last-Interval
  Merge** (`start` se sort karke har naye interval
  ko `res` ke aakhiri merged interval se compare
  aur merge karna).

- **Variables:**
  - `n`: intervals ki kul sankhya (`arr.length`).
  - `m`: har interval array ki length (`2`).
  - `res`: final merged `int[]` intervals ki list.
  - `addArr`: pehla interval copy karke `res` mein
    daalne ke liye `int[2]` array.
  - `i`: `1` se `n - 1` tak baaki intervals ko
    scan karne wala loop index.
  - `last`: `res` mein abhi tak judaa aakhiri
    merged interval (`int[]`).
  - `curr`: current interval `arr[i]` jise `last`
    ke saath overlap ke liye check kiya jaata hai.

- **Core Logic:**
  - Intervals ko unke start value (`a[0]`) ke
    hisaab se sort karte hain taaki overlapping
    intervals saath-saath aayein.
- Pehle interval `arr[0]` ko `addArr` mein copy
    karke `res` mein daal dete hain.
- `i = 1` se aage har `curr` interval ke liye
    `last` se compare karte hain:
    - Agar `curr[0] <= last[1]` hai, toh overlap ho
      raha hai—`last[1]` ko `Math.max(curr[1], last[1])`
      se expand kar dete hain.
    - Warna (`curr[0] > last[1]`), koi overlap nahi
      hai—`curr` ko seedha `res` mein add kar dete
      hain, jo agle steps ke liye naya `last` ban
      jaata hai.

- **Edge Cases:**
  - `curr` interval `last` ke poori tarah andar ho
    -> `Math.max(curr[1], last[1])` `last[1]` ko
    ghatne nahi deta aur outer end preserve
    rakhta hai.
  - Intervals exact boundary par touch karte hon
    (`curr[0] == last[1]`) -> `<=` condition se
    dono merge hokar ek interval ban jaate hain.
  - Koi bhi interval overlap na kare -> har `curr`
    alag se `res` mein add hota jaayega.

- **Complexity:**
  Time: `O(N log N)` (`Arrays.sort` mein `O(N log N)`
  aur single `for` loop mein `O(N)` linear pass) |
  Space: `O(N)` (`res` output list aur `addArr`)

### The "Why" Check
1. **Brute Force:**
   Har interval ke liye aage ke intervals par
   nested loop chala kar baar-baar check aur merge
   karna (`O(N^2)` tak ja sakta hai).
2. **Bottleneck:**
   Nested scanning mein wahi intervals dobara
   dekhe jaate the, jabki start-sorted order mein
   kisi bhi naye interval ka overlap sirf `res` ke
   aakhiri merged interval (`last`) se hi decide
   ho sakta hai.
3. **Optimization:**
   Inner `j` loop hata kar seedha `last` ke saath
   compare-and-expand karne se single pass mein
   kaam ho jaata hai aur overall time complexity
   guaranteed `O(N log N)` rehti hai.

---