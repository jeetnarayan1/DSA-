## Longest Subarray with Equal `0`s and `1`s (Zero-to-Minus-One Mapping + Earliest-Index HashMap)

- **Trigger (Pehchan):**
  Binary / `0`-`1` array mein aise contiguous
  subarray ki **maximum length** nikalni ho
  jisme `0`s aur `1`s ki sankhya **barabar** ho ->
  **`0 -> -1`, Otherwise `+1` + Earliest Prefix
  Sum Index (`map.putIfAbsent(currSum, i)`)**
  (`map` mein `0 -> -1` seed karna, har index `i`
  par `currSum += (arr[i] == 0) ? -1 : 1` jodna,
  `currSum` pehle aaya ho toh `i - map.get(currSum)`
  se length ka maximum `res` mein lena, aur
  `currSum` ka sabse pehla index `putIfAbsent`
  se bachaye rakhna).

- **Variables:**
  - `map`: `HashMap<Integer, Integer>` jo har
    `currSum` ki **sabse pehli** occurrence ka
    index store karta hai (`map.put(0, -1)` se
    start hota hai).
  - `res`: equal `0`s aur `1`s wale subarrays ki
    abhi tak mili sabse badi length (`0` se shuru).
  - `currSum`: `0 -> -1` aur non-zero `-> +1`
    mapping ke saath index `0` se index `i` tak ka
    running sum (`0` se shuru).
  - `i`: `0` se `arr.length - 1` tak array scan
    karne wala loop index.
  - `len`: current valid subarray ki length
    (`i - map.get(currSum)`).

- **Core Logic:**
  - `0` ko `-1` aur baaki values ko `+1` maanne
    par kisi subarray ka sum `0` tabhi hota hai
    jab usmein `0`s aur `1`s ki sankhya barabar
    ho.
  - `map.put(0, -1)` seed karte hain taaki agar
    index `0` se `i` tak `currSum == 0` ho jaaye,
    toh `len = i - (-1) = i + 1` se poori prefix
    subarray ki sahi length mil sake.
  - Har `i` par `currSum += (arr[i] == 0) ? -1 : 1`
    karte hain; agar `map.containsKey(currSum)`
    true ho, toh `int len = i - map.get(currSum)`
    nikaal kar `res = Math.max(res, len)` se
    maximum length update karte hain.
  - `map.putIfAbsent(currSum, i)` se `currSum` ka
    sirf **pehla (sabse chhota) index** store
    karte hain taaki aage aane wale indices ke
    saath `i - index` maximum length de sake.
  - Loop khatam hone par `res` return kar dete
    hain.

- **Edge Cases:**
  - Index `0` se lekar index `i` tak `0`s aur `1`s
    equal hon (jaise `[1, 0]`) -> `i = 1` par
    `currSum = 0`, `len = 1 - (-1) = 2`, aur
    `res = 2` aata hai.
  - Ek hi `currSum` multiple indices par aaye
    (jaise `[0, 1, 0, 1]`) -> `putIfAbsent`
    purana index rakhta hai, isliye `[0, 1, 0, 1]`
    ki poori length `4` `res` mein aati hai.
  - Sab `0`s ya sab `1`s hon -> koi `currSum`
    repeat nahi hoga, `map.containsKey(currSum)`
    kabhi true nahi hoga, aur `res` `0` return
    hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (single pass over `N` elements +
  `O(1)` average `HashMap` lookup/`putIfAbsent`) |
  Space: `O(N)` (`map` mein at most `N + 1` distinct
  prefix sums aur unke earliest indices store
  karne ke liye).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` ke liye ending index
   `j >= i` par nested loop chala kar `0`s aur
   `1`s ki count check karna aur `zeros == ones`
   par `j - i + 1` ka maximum lena (`O(N^2)`).
2. **Bottleneck:**
   Har subarray mein `0`s aur `1`s dobara ginne
   se `O(N^2)` time lagta tha.
3. **Optimization:**
   `0 -> -1` aur `else -> +1` mapping ke saath
   `currSum` ke earliest index ko `putIfAbsent`
   se track karne par `i - map.get(currSum)` se
   `O(1)` mein longest equal-`0/1` subarray ki
   length mil jaati hai aur poora kaam `O(N)` time
   mein ho jaata hai.

---