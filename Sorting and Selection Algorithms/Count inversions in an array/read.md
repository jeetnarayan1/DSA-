## Inversion Count (Merge Sort Counting)

- **Trigger (Pehchan):**
  Array mein aise pairs `(i, j)` ginne hon jahan
  `i < j` aur `arr[i] > arr[j]` -> **Merge Sort +
  Sorted Left-Half Block Count** (`merge` mein jab
  right element chhota aaye tab sorted left half
  ke bache hue elements ke saath saare inversions
  ek saath count karna).

- **Variables:**
  - `l`, `r`: current subarray range ke left aur
    right indices.
  - `mid`: range `[l..r]` ka midpoint jahan se
    array do halves mein bantta hai.
  - `cnt`: inversions ki count (`mergeSort` mein
    total aur `merge` mein current merge step ke
    inversions).
  - `temp`: merge karte waqt sorted elements rakhne
    wala temporary array (`size = r - l + 1`).
  - `left`, `right`: left half (`l..mid`) aur right
    half (`mid+1..r`) ke current scan pointers.
  - `k`: `temp` mein agla element bharne wala index.
  - `i`: `temp` se `arr[l..r]` mein wapas copy
    karne wala loop index.

- **Core Logic:**
  - `mergeSort` mein jab `l < r` ho, `mid` nikaal
    kar left (`l..mid`), right (`mid+1..r`), aur
    `merge(arr, l, mid, r)` se aane wale `cnt` ko
    add karte hain; `l >= r` par `0` return hota hai.
  - `merge` ke `while (left <= mid && right <= r)`
    loop mein agar `arr[left] <= arr[right]` ho, toh
    `temp[k++] = arr[left++]` karke `left` aage
    badhate hain (koi inversion nahi).
  - Agar `arr[left] > arr[right]` (`else`) aaye,
    toh kyunki `left..mid` sorted hai, `left` se
    `mid` tak ke sabhi elements `arr[right]` se
    bade hain—isliye `cnt += (mid - left + 1)` add
    karke `temp[k++] = arr[right++]` aur `right++`
    karte hain, phir bache elements copy karke `cnt`
    return karte hain.

- **Edge Cases:**
  - Array already sorted ho -> `arr[left] <= arr[right]`
    hamesha true rahega aur `cnt` `0` rahega.
  - Array reverse-sorted ho -> har right element
    par poore bache left block ka `mid - left + 1`
    judkar maximum `n * (n - 1) / 2` inversions
    aayenge.
  - Duplicate elements hon -> strict `arr[left] > arr[right]`
    se equal values par inversion count nahi badhta.
  - `l >= r` -> single element par `0` return hota
    hai.

- **Complexity:**
  Time: `O(N log N)` (`mergeSort` ki `log N` depth
  aur har level par `O(N)` merge + count) | Space:
  `O(N)` (`temp` array aur recursion call stack)

### The "Why" Check
1. **Brute Force:**
   Nested loops (`i` aur `j > i`) chala kar har
   pair `(i, j)` mein `arr[i] > arr[j]` check karte
   hue ek-ek inversion ginna (`O(N^2)`).
2. **Bottleneck:**
   Unsorted order mein har element ko aage ke
   saare elements se alag-alag compare karna padta
   tha, jisse `O(N^2)` time lagta tha.
3. **Optimization:**
   Sorting ke dauran `left..mid` ke sorted hone ka
   faayda utha kar `arr[left] > arr[right]` milte
   hi poore `(mid - left + 1)` block ke inversions
   ek saath `O(1)` mein count kar liye jaate hain.

---