## Find Duplicates in an Array (HashMap Count == 2 Trigger)

- **Trigger (Pehchan):**
  Array mein repeat hone wale elements ko collect
  karna ho (har duplicate element ek hi baar
  result mein aaye, chahe wo `2` baar aaye ya `3+`
  baar) -> **HashMap Frequency + Exact `2`
  Threshold Add** (`map` mein count update karte
  waqt jaise hi `map.get(ele) == 2` ho, `ele` ko
  `ans` mein add karna).

- **Variables:**
  - `map`: `HashMap<Integer, Integer>` jo har
    element `ele` ki abhi tak ki count store karta
    hai.
  - `ans`: `ArrayList<Integer>` jisme duplicate
    elements ek-ek baar collect hote hain.
  - `ele`: `arr` ke `for-each` loop mein current
    element.

- **Core Logic:**
  - `arr` ke har `ele` par `map.put(ele, map.getOrDefault(ele, 0) + 1)`
    se count badhate hain.
  - Turant baad `if (map.get(ele) == 2)` check karte
    hain: pehli baar aane par count `1` hota hai
    (add nahi hota), doosri baar aane par count `2`
    hotay hi `ans.add(ele)` se `ele` result mein
    jud jaata hai.
  - Agar `ele` `3` ya zyada baar aaye, toh count `3`
    ya usse bada hoga (`== 2` false), isliye `ele`
    `ans` mein dobara add nahi hota; loop ke baad
    `ans` return kar dete hain.

- **Edge Cases:**
  - Koi element `3` ya `4` baar repeat ho -> `== 2`
    condition sirf doosri occurrence par true hoti
    hai, isliye duplicate value `ans` mein repeat
    nahi hoti.
  - Koi duplicate na ho -> `map.get(ele) == 2`
    kabhi true nahi hoga aur khali `ans` return
    hoga.
  - Empty array, negative numbers, ya `0` hon ->
    `HashMap` aur `getOrDefault` sab par safely
    kaam karte hain.

- **Complexity:**
  Time: `O(N)` (single `for-each` pass + `O(1)`
  average `HashMap` insert/lookup aur `ArrayList`
  append) | Space: `O(N)` (`map` aur `ans` list
  ke liye)

### The "Why" Check
1. **Brute Force:**
   Nested loops (`i` aur `j > i`) chala kar har
   `arr[i] == arr[j]` pair dhoondhna aur `ans`
   mein already present hone ka check lagana (`O(N^2)`).
2. **Bottleneck:**
   Har element ke liye aage ke sabhi elements ko
   scan karne se `O(N^2)` time lagta tha, aur `3+`
   occurrences par duplicate entry ka risk rehta
   tha.
3. **Optimization:**
   `map` mein count track karke sirf `map.get(ele) == 2`
   par `ans.add(ele)` karne se single `O(N)` pass
   mein har duplicate value bina repeat hue collect
   ho jaati hai.

---