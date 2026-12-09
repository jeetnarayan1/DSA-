## Reverse Pairs (Merge Sort + Monotonic Two-Pointer Count)

- **Trigger (Pehchan):**
  Array mein aise pairs `(i, j)` ginne hon jahan
  `i < j` aur `arr[i] > 2 * arr[j]` (yahan `>`
  condition standard `<=` merge comparison se
  alag hai, isliye counting aur merging ko alag
  rakhte hain) -> **Merge Sort + Separate Monotonic
  Two-Pointer Count (`reverseCount`)** (pehle do
  sorted halves ke beech `arr[i] > 2 * arr[right]`
  pairs ginna, phir normal merge karna).

- **Variables:**
  - `l`, `r`: current subarray range ke left aur
    right indices.
  - `mid`: range `[l..r]` ka midpoint jahan se
    array do halves mein bantta hai.
  - `cnt`: reverse pairs ki count (`mergeSort`
    mein total aur `reverseCount` mein current
    split ke pairs).
  - `right` (in `reverseCount`): right sorted half
    (`mid + 1` se `r`) mein aage badhne wala pointer
    jo kabhi peeche nahi laut-ta (`O(N)` total).
  - `i` (in `reverseCount`): left sorted half (`l`
    se `mid`) ka current element index.
  - `temp`: normal `merge` ke dauran sorted elements
    store karne wala temporary array (`size = r - l + 1`).
  - `left`, `right`, `k`: normal merge ke two-pointers
    aur `temp` write index.

- **Core Logic:**
  - `mergeSort` mein `l < r` par left (`l..mid`),
    right (`mid+1..r`), aur `merge(arr, l, mid, r)`
    se aane wale `cnt` ko add karte hain (`l >= r`
    par `0` return hota hai).
  - `merge` se pehle `reverseCount` mein `i` ko
    `l` se `mid` tak chalaate hain: jab tak
    `right <= r && arr[i] > 2L * arr[right]` (note:
    `2 * arr[right]` mein overflow se bachne ke
    liye `2L * arr[right]` safe rehta hai), `right++`
    badhate hain; rukne par `(right - (mid + 1))`
    elements `arr[i]` ke saath valid pair banate
    hain aur `cnt` mein jud jaate hain.
  - Kyunki `arr[i]` badhta ja raha hai, `right` ko
    reset karne ki zaroorat nahi padti (`right`
    monotonically aage badhta hai), aur counting ke
    baad standard `while` loops se dono sorted
    halves `temp` mein merge hokar `arr[l..r]` mein
    copy ho jaate hain.

- **Edge Cases:**
  - Integer overflow on `2 * arr[right]` -> bade
    values (`Integer.MAX_VALUE` ke paas) par
    `2 * arr[right]` int overflow kar sakta hai,
    isliye `arr[i] > 2L * arr[right]` use karna
    zaroori hai.
  - Negative numbers -> e.g., `arr[i] = -3` aur
    `arr[right] = -2` par `-3 > -4` true hota hai;
    kyunki dono halves sorted hain, monotonic
    `right` pointer negative values par bhi sahi
    kaam karta hai.
  - Array already sorted (positive elements) ->
    `arr[i] > 2 * arr[right]` false rahega aur
    `cnt` `0` aayega.
  - `l >= r` -> single element par `0` return
    hota hai.

- **Complexity:**
  Time: `O(N log N)` (`log N` recursion levels aur
  har level par `reverseCount` + `merge` dono
  milkar `O(N)`) | Space: `O(N)` (`temp` array
  aur recursion call stack)

### The "Why" Check
1. **Brute Force:**
   Nested loops (`i` aur `j > i`) chala kar har
   pair ke liye `arr[i] > 2 * arr[j]` check karte
   hue `cnt` badhana (`O(N^2)`).
2. **Bottleneck:**
   Unsorted order mein har `i` ke liye poora right
   side scan karna padta tha, aur standard inversion
   count ki tarah ek hi `<=` merge comparison mein
   `2 * arr[right]` condition directly fit nahi
   hoti.
3. **Optimization:**
   Merge step se pehle dono halves ke sorted hone
   ka faayda utha kar monotonic `right` pointer se
   saare valid pairs `O(N)` mein count kar liye
   jaate hain, jisse overall complexity `O(N log N)`
   rehti hai.

---