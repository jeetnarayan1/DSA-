## Kth Largest Element (Partial Selection Sort - Maximum)

- **Trigger (Pehchan):**
  Unsorted array mein `k`-th sabse bada element
  dhundhna ho aur poore array ko sort karne ke
  bajaye sirf pehle `k` largest elements ko
  front mein laana kaafi ho -> **Partial Selection
  Sort (`k` Passes for Maximum)** (`k` iterations
  tak maximum element dhundh kar swap karna aur
  `k - 1` index ka element return karna).

- **Variables:**
  - `n`: array ki kul length (`arr.length`).
  - `i`: outer pass counter (`0` se `k - 1` tak
    chalta hai, jisme `i`-th largest element apni
    jagah lock hota hai).
  - `maxi`: `i` se `n - 1` ke beech ab tak mile
    sabse bade element ka index (`mini` ki jagah
    `maxi`).
  - `j`: unsorted portion (`i` se `n - 1`) mein
    maximum dhundhne wala scan pointer.
  - `temp`: `arr[i]` aur `arr[maxi]` ko swap karte
    waqt temporary storage variable.

- **Core Logic:**
  - `k`-th smallest ke bajaye `k`-th largest chahiye,
    isliye har pass mein sabse chhote (`<`) ke
    bajaye sabse bade (`>`) element ka index
    `maxi` dhoondhte hain.
  - `i` ko `0` se `k - 1` tak chalaate hain: har
    pass mein `i` se `n - 1` tak scan karke `maxi`
    nikalte hain aur `arr[i]` ke saath swap karke
    bada element aage set kar dete hain.
  - `k` passes ke baad `arr[k - 1]` mein `k`-th
    largest element aa jaata hai aur return ho
    jaata hai.

- **Edge Cases:**
  - `k == 1` -> `1` pass mein sabse bada element
    `arr[0]` par aayega aur return hoga.
  - `k == n` -> `n` passes ke baad sabse chhota
    element `arr[n - 1]` par aayega aur return
    hoga.
  - Negative ya duplicate values array mein hon ->
    `arr[j] > arr[maxi]` negative numbers ko bhi
    sahi compare karta hai aur duplicates apni
    count ke saath order mein aate hain.

- **Complexity:**
  Time: `O(k * N)` (worst case mein jab `k` `N` ke
  karib ho toh `O(N^2)`, chhote `k` ke liye
  `O(k * N)`) | Space: `O(1)` (in-place swaps aur
  constant extra variables)

### The "Why" Check
1. **Brute Force:**
   Poore array ko descending order mein sort karke
   `arr[k - 1]` return karna (`O(N log N)` ya
   `O(N^2)`).
2. **Bottleneck:**
   `k` ke baad ke elements ko order mein laane ka
   kaam `k`-th largest element nikalne ke liye
   zaroori nahi hota.
3. **Optimization:**
   Sirf `maxi` aur `>` comparison ke saath `k`
   passes chalane par `k` ke baad ki sorting bach
   jaati hai (`O(k * N)` time, `O(1)` space)—aur
   bade inputs ke liye min-heap (size `k`) ya
   Quickselect (`O(N)` average) aur fast hota hai.

---