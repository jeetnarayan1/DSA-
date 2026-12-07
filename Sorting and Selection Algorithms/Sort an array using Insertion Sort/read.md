## Insertion Sort (In-Place Swapping)

- **Trigger (Pehchan):**
  Array ko element-by-element sorted prefix mein
  insert karte hue in-place ascending order mein
  sort karna ho (jaise haath mein taash ke patte
  arrange karte hain) -> **Sorted Prefix Insertion
  via Adjacent Swap** (current element ko tab tak
  peeche swap karte jaana jab tak wo apne se bade
  pichhle element ke aage na aa jaaye).

- **Variables:**
  - `i`: current element ka index jise sorted
    left portion mein uski sahi jagah par place
    karna hai.
  - `j`: shifting/swapping pointer jo `i` se
    shuru hokar left ki taraf move karta hai jab
    tak `arr[j - 1] > arr[j]` rahe.
  - `temp`: adjacent elements swap karte waqt
    temporary storage variable.

- **Core Logic:**
  - Har index `i` par maante hain ki `0` se `i - 1`
    tak ka hissa pehle se sorted hai, aur `arr[i]`
    ko us sorted hisse mein sahi jagah bithana hai.
- `j` ko `i` par rakhkar tab tak `arr[j]` aur
    `arr[j - 1]` ko swap karte hain jab tak `j > 0`
    ho aur left neighbor bada ho (`arr[j - 1] > arr[j]`).
- Jaise hi left neighbor chhota ya barabar milta
    hai ya `j == 0` pahunchta hai, element apni
    sorted position par settle ho jaata hai aur
    agla `i` shuru hota hai.

- **Edge Cases:**
  - Array pehle se sorted ho -> `while` condition
    pehle hi check mein false hogi, koi swap nahi
    hoga aur time `O(N)` mein khatam ho jayega.
  - Array reverse-sorted ho -> har element ko
    shuru tak swap karna padega, worst-case `O(N^2)`
    swaps aur comparisons honge.
  - Array mein duplicate elements hon -> strict
    `arr[j - 1] > arr[j]` rakhne se barabar values
    swap nahi hotin aur stability bani rehti hai.

- **Complexity:**
  Time: Best `O(N)` (already sorted array), Average /
  Worst `O(N^2)` | Space: `O(1)` (in-place
  swapping aur constant extra variables)

### The "Why" Check
1. **Brute Force:**
   Har naye element ke liye ek naya array banakar
   sorted order mein elements copy karte jaana
   (`O(N^2)` time, `O(N)` space).
2. **Bottleneck:**
   Extra array banane se `O(N)` space kharch hoti
   thi, aur bina shifting/swapping ke naye element
   ki jagah banana mushkil hota tha.
3. **Optimization:**
   Sorted prefix ke andar `j` se peeche swap karte
   hue element ko in-place set karne se extra space
   `O(1)` ho jaati hai aur nearly/already sorted
   arrays par `O(N)` tak kaam ho jaata hai.

---