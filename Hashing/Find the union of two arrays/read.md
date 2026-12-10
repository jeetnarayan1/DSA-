## Union of Two Arrays (HashSet Deduplication)

- **Trigger (Pehchan):**
  Do arrays (`a` aur `b`) ke saare distinct elements
  ka union nikalna ho (kisi bhi array ka element
  missing na rahe aur koi element repeat na ho) ->
  **HashSet Union Set** (`a` aur `b` ke sabhi
  elements ko ek hi `HashSet` mein `add` karke
  unique values ko `ans` list mein bharna).

- **Variables:**
  - `set`: `HashSet<Integer>` jo `a` aur `b` ke
    saare unique elements ko ek saath store karta
    hai.
  - `ele`: `a`, `b`, aur `set` ke `for-each` loops
    mein current element.
  - `ans`: final `ArrayList<Integer>` jisme `set`
    ke unique elements collect hokar return hote
    hain.

- **Core Logic:**
  - Pehle `for (int ele : a)` loop se `a` ke har
    `ele` ko `set.add(ele)` karte hain, phir
    dusre `for (int ele : b)` loop se `b` ke har
    `ele` ko `set.add(ele)` karte hain—`HashSet`
    duplicates ko automatically ignore kar deta
    hai.
  - Tisre `for (int ele : set)` loop se har unique
    `ele` ko `ans.add(ele)` mein daal kar `ans`
    return kar dete hain (note: `HashSet` order
    preserve nahi karta, isliye output unsorted
    order mein aa sakta hai).

- **Edge Cases:**
  - `a` ya `b` mein se koi bhi array empty ho ->
    doosre non-empty array ke unique elements ka
    union sahi return hoga; dono empty hon toh
    khali `ans` aayega.
  - Dono arrays mein heavy duplicates ya common
    elements hon -> `set.add(ele)` har value ko
    sirf ek hi baar rakhta hai.
  - Negative numbers ya `0` hon -> `HashSet` sab
    par smoothly kaam karta hai.

- **Time & Space Complexity:**
  Time: `O(N + M)` (`N = a.length`, `M = b.length`
  ke saath `O(1)` average `HashSet.add` aur
  `ArrayList.add`) | Space: `O(N + M)` (`set`
  aur `ans` mein unique elements store karne ke
  liye).

### The "Why" Check
1. **Brute Force:**
   `a` aur `b` ke elements ko ek list mein jod
   kar har naye element ke liye poore result
   list ko scan karna ki wo pehle se hai ya nahi
   (`O((N + M)^2)`).
2. **Bottleneck:**
   Har element par duplicate check ke liye list
   ko dobara scan karne se quadratic time lagta
   tha.
3. **Optimization:**
   `HashSet` ke `O(1)` average `add(ele)` se
   duplicates apne aap chhat jaate hain aur poora
   union `O(N + M)` time mein mil jaata hai.

---