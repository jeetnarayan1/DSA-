## Quick Sort (Lomuto Partition)

- **Trigger (Pehchan):**
  Array ko average `O(N log N)` time aur `O(1)`
  auxiliary array space ke saath in-place sort
  karna ho -> **Pivot Partitioning + Recursive
  Subarray Sort** (ek pivot element chun kar usse
  uski exact sorted position par rakhna, taaki left
  mein chhote/barabar aur right mein bade elements
  aa jaayein, phir dono sides ko recursively sort
  karna).

- **Variables:**
  - `low`: current subarray range ka starting index.
  - `high`: current subarray range ka ending index.
  - `pivot` (in `partition`): `arr[high]` ko pivot
    value maana gaya hai jiske hisaab se elements
    partition hote hain.
  - `i`: `pivot` se chhote ya barabar elements ke
    zone ki last index boundary (`low - 1` se shuru
    hoti hai).
  - `j`: `low` se `high - 1` tak scan karke elements
    ko `pivot` se compare karne wala pointer.
  - `pivot` (in `quickSort`): `partition` se
    return hone wala final sorted index jahan pivot
    settle hua hai.
  - `temp`: `swap` helper mein do elements ko
    adlah-badli karne wala temporary variable.

- **Core Logic:**
  - Jab tak `low < high` ho, `partition` call
    karke `arr[high]` ko uski sahi sorted jagah par
    bithate hain aur uska index lete hain; phir
    left (`low` se `pivot - 1`) aur right (`pivot + 1`
    se `high`) hisson par `quickSort` chalate hain.
  - `partition` mein `j` se scan karte waqt jab bhi
    `arr[j] <= pivot` mile, `i` ko aage badha kar
    `arr[i]` aur `arr[j]` swap karte hain taaki
    `<= pivot` elements left side mein jama hon.
  - Loop khatam hone ke baad `arr[i + 1]` ko
    `arr[high]` (pivot) se swap karke pivot ko uski
    final position par lock kar dete hain aur `i + 1`
    return karte hain.

- **Edge Cases:**
  - Array already sorted ya reverse-sorted ho ->
    `arr[high]` pivot lene par partitions unequal
    (`0` aur `n - 1`) ban sakte hain, jisse worst-case
    time `O(N^2)` tak ja sakta hai.
  - Single element ya empty range (`low >= high`) ->
    base condition se turant return ho jaata hai.
  - Duplicate elements hon -> `arr[j] <= pivot`
    unhe left zone mein rakhta hai aur algorithm
    sahi kaam karta hai (halanki Lomuto partition
    unstable hoti hai).

- **Complexity:**
  Time: Best / Average `O(N log N)`, Worst `O(N^2)`
  (already sorted / reverse sorted with last-element
  pivot) | Space: Average `O(log N)` recursion call
  stack (worst case `O(N)` skewed stack; auxiliary
  array space `O(1)`)

### The "Why" Check
1. **Brute Force:**
   Har step mein minimum/maximum dhoondhne ya
   adjacent swaps karne wali `O(N^2)` sorting
   techniques.
2. **Bottleneck:**
   `O(N^2)` approaches bade arrays par slow hoti
   hain, jabki merge sort mein merging ke liye
   extra `O(N)` array lagta hai.
3. **Optimization:**
   Pivot ke around in-place partition karne se
   bina extra `O(N)` array ke average `O(N log N)`
   time mil jaata hai, aur recursion ke baad kisi
   alag merge step ki zaroorat nahi padti.

---


## Quick Sort (Hoare's Partition Scheme)

- **Trigger (Pehchan):**
  Array ko in-place partition karna ho jahan
  left pointer (`i`) aage badhe aur right pointer
  (`j`) peeche aaye, galat side ke pairs swap
  hon, aur `j` par partition split point mile ->
  **Two-Pointer inward Scan & Swap (`Hoare's
  Partition`)** (start element ko pivot maan kar
  dono end se inward pointers move karna aur
  cross hone par `j` return karna).

- **Variables:**
  - `low`: current subarray range ka starting index.
  - `high`: current subarray range ka ending index.
  - `pivot`: `arr[low]` ko partition reference value
    maana gaya hai.
  - `i`: left se right move karne wala pointer jo
    `pivot` se bada ya barabar element dhoondhta
    hai.
  - `j`: right se left move karne wala pointer jo
    `pivot` se chhota ya barabar element dhoondhta
    hai; loop khatam hone par yahi partition index
    return hota hai.

- **Core Logic:**
  - `i` ko `low` aur `j` ko `high` se shuru karke
    jab tak `i <= j` ho, `i` ko tab tak aage badhate
    hain jab tak `arr[i] < pivot` rahe, aur `j` ko
    tab tak peeche laate hain jab tak `arr[j] > pivot`
    rahe.
- Agar `i <= j` ho, toh `arr[i]` aur `arr[j]` ko
    swap karke `i++` aur `j--` kar dete hain taaki
    chhote elements left side aur bade elements right
    side chale jaayein.
- Jab pointers cross kar jaayein (`i > j`), toh
    loop ruk jaata hai aur `j` return hota hai;
    iske baad caller mein `[low..j]` aur `[j+1..high]`
    par recursion chalta hai (`pivot` index fixed
    honay ke bajaye split boundary `j` milti hai).

- **Edge Cases:**
  - Array already sorted ya reverse-sorted ho ->
    unbalanced splits ban sakte hain, jisse worst-case
    time `O(N^2)` ja sakta hai.
  - Duplicate elements zyada hon -> strict `<` aur
    `>` inner `while` loops pointers ko aage-peeche
    move karte rehte hain, jisse Lomuto ke muqable
    kam swaps hote hain (dhyaan rahe: `pivot` ko
    `arr[low]` lene par `j` kabhi `high` ke barabar
    na pahunche, warna `[low..j]` aur `[j+1..high]`
    mein infinite recursion ka risk ho sakta hai).
  - `low >= high` -> single element ya invalid range
    par partition ki zaroorat nahi hoti.

- **Complexity:**
  Time: Best / Average `O(N log N)`, Worst `O(N^2)` |
  Space: Average `O(log N)` recursion stack (worst
  case `O(N)` skewed stack; auxiliary array space
  `O(1)`)

### The "Why" Check
1. **Brute Force:**
   Har partition step par elements ko naye left
   aur right arrays mein copy karke re-assemble
   karna (`O(N)` extra space).
2. **Bottleneck:**
   Extra arrays memory lete hain, aur Lomuto
   partition mein zyada swaps/comparisons lag
   sakte hain.
3. **Optimization:**
   Dono ends se inward two-pointer scan aur swap
   karne se Lomuto ke muqable lagbhag 3x kam swaps
   mein in-place partition ho jaata hai aur
   auxiliary array space `O(1)` rehti hai.

---

Lomuto Partition: Aakhir mein pivot ko i + 1 par swap karke lock kar deta hai. Toh pivot khud apni pakki jagah baith jaata hai: pivot ke left mein sab <= pivot aur right mein sab > pivot.

Hoare's Partition: pivot (5) ko alag se lock nahi karta; wo swap hokar kahin bhi ja sakta hai (jaise pichhle dry run mein 5 end mein chala gaya tha). Yahan guarantee ye hoti hai ki left part [low..j] ke har element <= right part [j+1..high] ke har element hote hain, lekin j ke andar ya bahar selected pivot element ka exact index fixed nahi hota.