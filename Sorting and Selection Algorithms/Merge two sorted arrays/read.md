## Merge Two Sorted Arrays Without Extra Space (Auxiliary Array Approach)

- **Trigger (Pehchan):**
  Do pehle se sorted arrays (`arr1` aur `arr2`) ko
  aapas mein is tarah merge karna ho ki dono arrays
  milkar overall sorted order banayein aur pehle
  `n` elements `arr1` mein tatha baaki `m` elements
  `arr2` mein rahein -> **Two-Pointer Merge into
  Combined Buffer + Split Back** (`i` aur `j` se
  dono sorted arrays ke elements compare karke
  `merged` mein rakhna aur phir wapas `arr1` aur
  `arr2` mein baantna).

- **Variables:**
  - `n`: `arr1` ki length.
  - `m`: `arr2` ki length.
  - `i`: `arr1` mein current element ka pointer (`0`
    se `n - 1` tak).
  - `j`: `arr2` mein current element ka pointer (`0`
    se `m - 1` tak).
  - `merged`: size `n + m` ka temporary array jisme
    dono sorted arrays ke elements combined sorted
    order mein store hote hain.
  - `k`: `merged` array mein agla element likhne ka
    index.

- **Core Logic:**
  - `i` aur `j` ko shuru se chalaate hain; har step
    mein `arr1[i]` aur `arr2[j]` mein jo chhota (ya
    barabar) ho, use `merged[k++]` mein daalte hain
    aur us pointer ko aage badhate hain.
- Jab ek array khatam ho jaaye, toh doosre array
    ke bache hue elements ko `merged` mein copy
    kar dete hain.
- Phir `merged` ke pehle `n` elements ko `arr1`
    mein aur baaki `m` elements (`n + j`) ko `arr2`
    mein wapas copy kar dete hain.

- **Edge Cases:**
  - Ek array ke saare elements doosre array ke
    sabhi elements se chhote hon -> pehla array
    poora `merged` mein jaayega aur phir doosra
    array, aur split karne par dono apne-apne
    sorted blocks mein waise hi aa jaayenge.
  - Dono arrays mein duplicate values hon ->
    `arr1[i] <= arr2[j]` rakhne se `arr1` ke
    elements pehle aate hain aur order clean rehta
    hai.
  - Kisi ek array ki length `1` ho -> boundary
    loops (`while (i < n)` ya `while (j < m)`)
    bache elements bina galti ke copy kar dete hain.

- **Complexity:**
  Time: `O(n + m)` (har element ek baar `merged`
  mein aur ek baar wapas `arr1`/`arr2` mein copy
  hota hai) | Space: `O(n + m)` (`merged` array ke
  liye; halanki problem statement aksar `O(1)`
  auxiliary space maangti hai, yahan `merged` buffer
  use hua hai)

### The "Why" Check
1. **Brute Force:**
   Dono arrays ke elements ko ek naye array mein
   daal kar poora sort karna (`O((n + m) log(n + m))`
   time, `O(n + m)` space).
2. **Bottleneck:**
   `arr1` aur `arr2` ke pehle se sorted hone ka
   faayda na uthaane se full sorting ka extra time
   lag raha tha.
3. **Optimization:**
   Two-pointer merge se `O(n + m)` time mein sorted
   sequence ban jaata hai, aur aage isse bhi behtar
   `O(1)` space ke liye end-of-`arr1` vs.
   start-of-`arr2` swap + sort ya gap method use
   kiya ja sakta hai.

---