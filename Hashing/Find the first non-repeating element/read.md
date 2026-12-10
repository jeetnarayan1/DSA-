## First Non-Repeating Element (HashMap Frequency + Left-to-Right Scan)

- **Trigger (Pehchan):**
  Array mein pehla aisa element nikalna ho jo
  poore array mein sirf **ek baar** aaya ho
  (occurrence order mein sabse pehle non-duplicate
  element) -> **Two-Pass HashMap Frequency +
  Original Order Scan** (pehle pass mein har
  element ki count `map` mein bharna, doosre pass
  mein `arr` ke order mein pehla `map.get(ele) == 1`
  wala element return karna).

- **Variables:**
  - `map`: `HashMap<Integer, Integer>` jo har
    element `ele` ki total frequency store karta
    hai.
  - `ele`: `arr` ke `for-each` loops mein current
    element.

- **Core Logic:**
  - Pehle `for (int ele : arr)` loop mein
    `map.put(ele, map.getOrDefault(ele, 0) + 1)`
    se har element ki total count `map` mein record
    karte hain (taaki `ele` ke baad mein repeat
    hone ki jaankari bhi pehle hi mil jaaye).
  - Dusre `for (int ele : arr)` loop mein left
    to right array ke order mein check karte hain:
    jaise hi `map.get(ele) == 1` mile, wahi pehla
    non-repeating element hota hai aur turant
    `return ele` kar dete hain.
  - Agar koi bhi element `1` count wala nahi milta
    toh `return 0` (ya problem constraint ke
    hisaab se fallback value; dhyan rahe: agar
    `0` khud ek valid array element ho sakta hai
    toh problem statement ke sentinel value jaise
    `0` ya `-1` ka dhyan rakhna zaroori hai).

- **Edge Cases:**
  - Saare elements repeat ho rahe hon -> loop ke
    baad fallback `0` return hoga.
  - Pehla element hi unique ho (jaise `[9, 4, 9, 6]`)
    -> pehle `ele = 9` ka count `2` hoga, phir
    doosre loop mein `ele = 4` par `map.get(4) == 1`
    milte hi `4` return hoga.
  - Negative numbers ya `0` array mein hon ->
    `HashMap` keys aur `map.get(ele) == 1` dono
    par smoothly kaam karte hain.

- **Complexity:**
  Time: `O(N)` (do `O(N)` loops + `O(1)` average
  `HashMap` operations) | Space: `O(N)` (`HashMap`
  mein distinct elements ki frequency store karne
  ke liye)

### The "Why" Check
1. **Brute Force:**
   Har index `i` ke liye poore array (`0` se `n - 1`,
   `j != i`) par scan karke check karna ki `arr[i]`
   kisi aur jagah toh nahi aa raha (`O(N^2)`).
2. **Bottleneck:**
   Har element ka repeat status jaanne ke liye
   baaki array ko dobara-dobara check karna padta
   tha, jisse `O(N^2)` time lagta tha.
3. **Optimization:**
   Pehle pass mein `map` se saari frequencies
   precompute karke doosre pass mein `map.get(ele) == 1`
   se `O(1)` lookup karte hain, jisse `O(N)` time
   mein pehla non-repeating element mil jaata hai.

---