## Kth Smallest Element (Partial Selection Sort)

- **Trigger (Pehchan):**
  Unsorted array mein `k`-th sabse chhota element
  dhundhna ho aur poore array ko sort karne ke
  bajaye sirf pehle `k` smallest elements ko
  front mein laana kaafi ho -> **Partial Selection
  Sort (`k` Passes Only)** (`k` iterations tak
  minimum element dhundh kar swap karna aur `k - 1`
  index ka element return karna).

- **Variables:**
  - `n`: array ki kul length (`arr.length`).
  - `i`: outer pass counter (`0` se `k - 1` tak
    chalta hai, jisme `i`-th smallest element apni
    jagah lock hota hai).
  - `mini`: `i` se `n - 1` ke beech ab tak mile
    sabse chhote element ka index.
  - `j`: unsorted portion (`i` se `n - 1`) mein
    minimum dhundhne wala scan pointer.
  - `temp`: `arr[i]` aur `arr[mini]` ko swap karte
    waqt temporary storage variable.

- **Core Logic:**
  - Poori sorting karne ke bajaye `i` ko sirf `0`
    se `k - 1` tak chalaate hain kyunki humein
    sirf `k`-th position (`k - 1` index) par baitha
    element chahiye.
- Har pass `i` mein `i` se `n - 1` tak scan karke
    sabse chhote element ka index `mini` nikaalte
    hain aur `arr[i]` ke saath swap kar dete hain.
- `k` passes poore hone ke baad `arr[k - 1]` mein
    `k`-th smallest element aa jaata hai aur wahi
    return kar diya jaata hai.

- **Edge Cases:**
  - `k == 1` -> sirf `1` pass chalega, sabse
    chhota element `arr[0]` par aayega aur return
    hoga.
  - `k == n` -> poore `n` passes chal kar largest
    element `arr[n - 1]` par aayega aur return
    hoga.
  - Duplicate values array mein hon -> duplicate
    elements bhi apni-apni count ke hisaab se
    order mein aate hain aur `k - 1` index par sahi
    `k`-th smallest value milti hai.

- **Complexity:**
  Time: `O(k * N)` (worst case mein jab `k` `N` ke
  karib ho toh `O(N^2)`, aur chhote `k` ke liye
  `O(k * N)`) | Space: `O(1)` (in-place swaps aur
  constant extra variables)

### The "Why" Check
1. **Brute Force:**
   Poore array ko `Arrays.sort` ya full selection
   sort se sort karke `arr[k - 1]` return karna
   (`O(N log N)` ya `O(N^2)`).
2. **Bottleneck:**
   `k` ke baad ke elements ko sort karne par jo
   kaam hota hai, wo `k`-th smallest element ke
   liye zaroori nahi hota.
3. **Optimization:**
   Sirf `k` passes chalane se `k` ke baad ki
   unnecessary sorting bach jaati hai (`O(k * N)`
   time, `O(1)` space), aur aur tezi chahiye toh
   min-heap / max-heap ya Quickselect (`O(N)` average)
   use kiya ja sakta hai.

---