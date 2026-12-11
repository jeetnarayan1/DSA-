## Two Sum Existence (Single-Pass HashSet Complement Lookup)

- **Trigger (Pehchan):**
  Unsorted array mein check karna ho ki koi aisa
  pair `(a, b)` exist karta hai ya nahi jinka sum
  `target` ke barabar ho -> **Single-Pass HashSet
  Complement (`target - ele`)** (current element
  `ele` ke liye `rem = target - ele` ko `set` mein
  dhundhna; na mile toh `ele` ko `set` mein add
  karna).

- **Variables:**
  - `set`: `HashSet<Integer>` jo abhi tak dekhe
    gaye elements ko store karta hai taaki aane
    wale elements ka complement `O(1)` mein mil
    sake.
  - `ele`: `arr` ke `for-each` loop mein current
    element.
  - `rem`: current `ele` ko `target` banane ke
    liye zaroori complement (`target - ele`).

- **Core Logic:**
  - `arr` ke har `ele` par `int rem = target - ele`
    nikalte hain aur `if (set.contains(rem))` check
    karte hain: `rem` pehle se `set` mein mil jaaye
    toh turant `return true` kar dete hain (kyunki
    `rem` pehle aa chuka hai aur `ele` abhi aaya
    hai, isliye do alag indices ka valid pair ban
    raha hai).
  - Agar `set.contains(rem)` false ho, toh
    `set.add(ele)` karke `ele` ko aage ke
    elements ke complement ke roop mein `set` mein
    daal dete hain; loop khatam hone par koi pair
    na mile toh `return false`.

- **Edge Cases:**
  - Same element ko khud se jodkar `target`
    banana (jaise `target = 6` aur array mein
    sirf ek `3` ho) -> `rem = 3` check `set.add(3)`
    se pehle hota hai, isliye ek hi `3` dobara
    pair nahi banta; do `3` hon toh pehle `3` ke
    `add` ke baad dusre `3` par `true` aata hai.
  - Negative numbers, `0`, ya negative `target`
    hon -> `target - ele` subtraction aur `HashSet`
    dono par sahi kaam karta hai.
  - Empty ya single-element array -> loop chal kar
    `false` return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (single pass + `O(1)` average
  `HashSet.contains` aur `HashSet.add`) | Space:
  `O(N)` (`HashSet` mein worst case `N` elements
  store karne ke liye).

### The "Why" Check
1. **Brute Force:**
   Nested loops (`i` aur `j > i`) chala kar har
   pair ke liye `arr[i] + arr[j] == target` check
   karna (`O(N^2)`).
2. **Bottleneck:**
   Har element `arr[i]` ke liye aage ke sabhi
   elements ko scan karke `target - arr[i]`
   dhoondhne se `O(N^2)` time lagta tha.
3. **Optimization:**
   Seen elements ko `HashSet` mein rakh kar `rem`
   ka `O(1)` lookup karne se nested loop khatam ho
   jaata hai aur single `O(N)` pass mein answer
   mil jaata hai.

---