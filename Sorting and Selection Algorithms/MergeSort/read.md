## Merge Sort (Divide and Conquer)

- **Trigger (Pehchan):**
  Array ko guaranteed `O(N log N)` time mein
  stable sorting ke saath sort karna ho -> **Divide
  and Conquer + Sorted Two-Pointer Merge** (array
  ko do aadhe hisson mein todna, dono ko sort karna,
  aur phir do sorted halves ko merge karna).

- **Variables:**
  - `mid`: current subarray range `[l..r]` ka
    midpoint jahan se array do halves mein bantta
    hai.
  - `n`: merge ki ja rahi current subarray range
    `[l..r]` ki total length.
  - `temp`: do sorted halves ko merge karte waqt
    sorted elements rakhne ke liye temporary array.
  - `left`: left sorted half (`l` se `mid`) mein
    current element point karne wala index.
  - `right`: right sorted half (`mid + 1` se `r`)
    mein current element point karne wala index.
  - `k`: `temp` array mein agla sorted element
    bharne wala write index.
  - `i`: `temp` ke sorted elements ko wapas
    original array ke `[l..r]` range mein copy
    karne wala loop index.

- **Core Logic:**
  - Jab tak `l < r` ho, range ko `mid` par todte
    hain, left half aur right half ko recursively
    sort karte hain, aur phir `merge` se dono sorted
    hisson ko jodh dete hain.
  - `merge` mein `left` aur `right` pointers se dono
    sorted halves ke elements compare karke chhota
    (ya barabar) element `temp` mein daalte hain;
    kisi ek half ke elements khatam hone par bache
    hue elements ko `temp` mein copy kar dete hain.
  - Aakhir mein `temp` ke sorted elements ko `i - l`
    offset ke saath `arr[l..r]` mein wapas rakh
    dete hain.

- **Edge Cases:**
  - Single element ya empty range (`l >= r`) ->
    base case hit hokar seedha return ho jaata hai,
    koi extra kaam nahi hota.
  - Array pehle se sorted ya reverse-sorted ho ->
    divide-and-merge structure har case mein
    `O(N log N)` steps hi leta hai.
  - Duplicate elements hon -> `arr[left] <= arr[right]`
    rakhne se left half ka element pehle aata hai
    aur sorting stable bani rehti hai.

- **Complexity:**
  Time: `O(N log N)` (`log N` levels of splitting
  aur har level par `O(N)` merging) | Space: `O(N)`
  (`temp` array aur recursion call stack ke liye)

### The "Why" Check
1. **Brute Force:**
   Har step mein minimum ya adjacent swap dhoondhte
   hue quadratic comparisons karna (`O(N^2)` sorting
   approaches).
2. **Bottleneck:**
   Bade arrays par `O(N^2)` comparisons/swaps slow
   pad jaate hain, aur unsorted blocks ko ek saath
   order mein laane ke liye pehle chhote sorted
   parts hona zaroori hota hai.
3. **Optimization:**
   Problem ko aadha-aadha baant kar (`log N` depth)
   do sorted halves ko linear time (`O(N)`) mein
   merge karne se worst-case time bhi `O(N log N)`
   aur stability dono mil jaate hain.

---