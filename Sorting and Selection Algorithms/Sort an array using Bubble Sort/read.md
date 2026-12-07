## Bubble Sort (Optimized with Early Exit)

- **Trigger (Pehchan):**
  Adjacent pairs compare aur swap karke array ko
  in-place ascending order mein sort karna ho, jahan
  har pass mein sabse bada element end mein bubble
  hokar apni sahi jagah baith jaaye -> **Adjacent
  Pair Swap + Early Stop Flag** (`swaped` flag se
  already sorted array par loop jaldi rokna).

- **Variables:**
  - `i`: current pass ki upper boundary (har pass
    ke baad `i` ke aage ke elements sort ho chuke
    hote hain).
  - `j`: current adjacent comparison ka left index
    (`arr[j]` aur `arr[j + 1]` compare hote hain).
  - `swaped`: ye track karne wala flag ki is pass
    mein koi swap hua ya nahi (`false` rehne par
    array pehle se sorted hai).
  - `temp`: adjacent elements swap karte waqt
    temporary variable.

- **Core Logic:**
  - Outer pass `i` ko peeche laate hain kyunki har
    iteration mein sabse bada bacha hua element `i`
    position par settle ho jaata hai.
- Inner loop mein `0` se `i - 1` tak adjacent
    elements check karte hain; agar `arr[j] > arr[j + 1]`
    ho toh dono ko swap karte hain aur `swaped` ko
    `true` set kar dete hain.
- Kisi pass ke khatam hone par agar `swaped` abhi
    bhi `false` ho, toh matlab koi swap nahi hua aur
    array sort ho chuka hai—wahin se `break` karke
    baaki passes bacha lete hain.

- **Edge Cases:**
  - Array pehle se sorted ho -> pehle hi pass mein
    koi swap nahi hoga, `swaped` `false` rahega aur
    loop turant break hokar `O(N)` mein khatam ho
    jayega.
  - Array reverse-sorted ho -> har comparison par
    swap hoga, worst-case `O(N^2)` comparisons aur
    swaps lagenge.
  - Array mein duplicate elements hon -> strict
    `arr[j] > arr[j + 1]` swap na karne se equal
    elements ka relative order bana rehta hai.

- **Complexity:**
  Time: Best `O(N)` (already sorted par early break),
  Average / Worst `O(N^2)` | Space: `O(1)` (in-place
  swapping aur constant extra variables)

### The "Why" Check
1. **Brute Force:**
   Bina kisi flag ke poore `(n - 1)` passes aur
   har pass mein saare adjacent comparisons
   chalana, chahe array pehle hi sort kyun na ho
   gaya ho (`O(N^2)` har case mein).
2. **Bottleneck:**
   Array beech mein hi sort ho jaane ke baad bhi
   extra passes chalana aur har swap ke liye naya
   structure sochna time barbad karta tha.
3. **Optimization:**
   `swaped` boolean flag lagane se sorted array par
   faaltu passes turant ruk jaate hain (`O(N)` best
   case) aur in-place swap se space `O(1)` rehti
   hai.

---