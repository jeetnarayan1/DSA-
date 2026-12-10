## Frequency of Elements in an Array (HashMap Counting)

- **Trigger (Pehchan):**
  Array ke har distinct element ki frequency
  (kitni baar aaya hai) ginni ho aur `[element,
  frequency]` pairs ki list banani ho ->
  **HashMap Frequency Count** (`HashMap` mein
  `ele -> count` store karke entries ko `ans`
  list mein collect karna).

- **Variables:**
  - `map`: `HashMap<Integer, Integer>` jo har
    element (`key`) ko uski count (`value`) se
    map karta hai.
  - `ele`: `arr` ke `for-each` loop mein current
    element.
  - `entry`: `map.entrySet()` ka current
    key-value pair (`entry.getKey()` = element,
    `entry.getValue()` = frequency).
  - `temp`: har unique element aur uski count
    rakhne wali chhoti `ArrayList<Integer>`.
  - `ans`: final `ArrayList<ArrayList<Integer>>`
    jisme saare `[element, count]` pairs add
    hote hain.

- **Core Logic:**
  - `arr` ke har `ele` par loop chala kar
    `map.put(ele, map.getOrDefault(ele, 0) + 1)`
    se frequency `1` se badhate hain (agar `ele`
    pehle se `map` mein nahi hai toh default `0`
    lekar `1` store hota hai).
  - `map.entrySet()` par loop chala kar har
    `entry` ke liye naya `temp` banate hain,
    `temp.add(entry.getKey())` aur
    `temp.add(entry.getValue())` karte hain, aur
    `ans.add(temp)` kar dete hain.
  - Loop ke baad `ans` return kar dete hain (note:
    `HashMap` order preserve nahi karta, isliye
    output kisi bhi order mein aa sakta hai).

- **Edge Cases:**
  - Empty array (`arr.length == 0`) -> dono loops
    `0` baar chalenge aur khali `ans` return hoga.
  - Sab elements unique hon -> har `ele` ki
    frequency `1` aayegi aur `ans` mein `n` pairs
    honge.
  - Negative numbers, `0`, ya duplicates hon ->
    `HashMap` ke keys/values aur `getOrDefault`
    sab par smoothly kaam karte hain.

- **Complexity:**
  Time: `O(N)` (average `O(1)` `HashMap` insert/
  lookup ke saath `N` elements + unique keys
  iteration) | Space: `O(N)` (`HashMap` aur `ans`
  list mein unique elements store karne ke liye)

### The "Why" Check
1. **Brute Force:**
   Har element `arr[i]` ke liye poore array par
   dusra loop chala kar count ginna (`O(N^2)`),
   aur already counted elements ko skip karne ke
   liye extra checks/visited tracking karna.
2. **Bottleneck:**
   Same element ke liye baar-baar poore array ko
   scan karne se `O(N^2)` time lagta tha.
3. **Optimization:**
   `HashMap` se har `ele` ki count ek hi pass
   mein direct `O(1)` lookup/update se track kar
   lete hain, jisse overall time `O(N)` ho jaata
   hai.

---