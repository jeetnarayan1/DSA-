## Single Element in a Sorted Array with Adjacent Pairs (Step-2 Linear Scan)

- **Trigger (Pehchan):**
  Sorted array (`arr`) mein baaki saare elements
  adjacent pairs mein aate hain aur sirf **ek hi
  element** single (`once`) aata hai, jise adjacent
  pair mismatch se dhoondhna ho -> **Even-Index
  Pair Step (`i += 2`) Scan** (`0` se `n - 2` tak
  `2`-`2` ke jump mein `arr[i] != arr[i + 1]` check
  karna; mismatch milte hi `arr[i]` return karna,
  aur loop khatam hone par last element `arr[n - 1]`
  return karna).

- **Variables:**
  - `n`: sorted array `arr` ki length
    (`arr.length`).
  - `i`: loop index jo `0` se start hokar har
    iteration mein `2` se badhta hai (`i += 2`),
    taaki har adjacent pair `(arr[i], arr[i + 1])`
    ko check kiya ja sake.

- **Core Logic:**
  - Jab tak single element nahi aata, sorted array
    mein pairs `(0, 1)`, `(2, 3)`, `(4, 5)`...
    par `arr[i] == arr[i + 1]` rehta hai.
  - `for (int i = 0; i < n - 1; i += 2)` loop mein
    jaise hi kisi pair ke liye `arr[i] != arr[i + 1]`
    milta hai, iska matlab pair yahin break hua
    hai aur `arr[i]` hi wo single element hai—turant
    `return arr[i]` kar dete hain.
  - Agar `0` se `n - 2` tak saare pairs matched
    mil jaayein, toh aakhri element `arr[n - 1]`
    hi akela bacha hota hai, isliye `return arr[n - 1]`
    kar dete hain.

- **Edge Cases:**
  - Single element sabse pehle index `0` par ho
    (jaise `[1, 2, 2, 3, 3]`) -> `i = 0` par hi
    `arr[0] != arr[1]` true hoga aur `1` return
    hoga.
  - Single element sabse aakhir mein index `n - 1`
    par ho (jaise `[1, 1, 2, 2, 3]`) -> loop
    `i = 0` aur `i = 2` par match paakar khatam
    hoga aur `arr[n - 1]` (`3`) return hoga.
  - Array mein sirf `1` element ho (`n == 1`, jaise
    `[7]`) -> `i < n - 1` (`0 < 0`) false hoga
    aur `arr[0]` (`7`) return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (loop `n / 2` steps chalta hai,
  jo `O(N)` hai; note: agar sorted array aur
  pair-index parity se binary search use karein
  toh ise `O(log N)` mein bhi solve kiya ja sakta
  hai) | Space: `O(1)` (sirf `n` aur `i` variables
  use ho rahe hain, koi extra memory nahi).

### The "Why" Check
1. **Brute Force:**
   Har element `arr[i]` ke liye poore array mein
   uski frequency ginna aur jiski count `1` ho
   use return karna (`O(N^2)`).
2. **Bottleneck:**
   Har element ki count baar-baar ginne se
   `O(N^2)` time lagta tha, aur sorted pairs ki
   property ka use nahi ho raha tha.
3. **Optimization:**
   Sorted array ke adjacent pairs par `i += 2`
   step se scan karne par `O(N)` time aur `O(1)`
   space mein single element mil jaata hai (aur
   binary search se ise `O(log N)` tak optimize
   kiya ja sakta hai).
