## Longest Subarray with Sum Equals K (Prefix Sum + Earliest-Index HashMap)

- **Trigger (Pehchan):**
  Contiguous subarray ka sum exactly `k` ke barabar
  ho (aur array mein negative numbers ya `0` bhi ho
  sakte hain, isliye sliding window kaam nahi karegi)
  aur aise subarrays ki **maximum length**
  nikalni ho -> **Prefix Sum (`prefixSum`) +
  Earliest Index Tracking (`putIfAbsent`)** (`map`
  mein `0 -> -1` seed karna, `prefixSum - k` milne
  par `i - map.get(prefixSum - k)` se length ka
  maximum `res` mein lena, aur `prefixSum` ka
  sabse pehla index `putIfAbsent(prefixSum, i)`
  se bachaye rakhna).

- **Variables:**
  - `map`: `HashMap<Integer, Integer>` jo har
    `prefixSum` ki **sabse pehli** occurrence ka
    index store karta hai (`map.put(0, -1)` se
    start hota hai).
  - `res`: sum `k` wale subarrays ki abhi tak
    mili sabse badi length (`0` se shuru).
  - `prefixSum`: index `0` se index `i` tak ka
    running sum (`0` se shuru).
  - `i`: `0` se `arr.length - 1` tak array scan
    karne wala loop index.
  - `indx`: `map.get(prefixSum - k)` se mila wo
    earliest index jahan `prefixSum - k` bana
    tha (uske agle index `indx + 1` se `i` tak
    ka sum `k` hota hai, isliye length `i - indx`
    banti hai).

- **Core Logic:**
  - `map.put(0, -1)` isliye zaroori hai kyunki
    agar index `0` se `i` tak ka `prefixSum` khud
    `k` ho (`prefixSum - k == 0`), toh `i - (-1)`
    se sahi length `i + 1` milti hai.
  - Har `i` par `prefixSum += arr[i]` karte hain;
    agar `map.containsKey(prefixSum - k)` true ho,
    toh `indx = map.get(prefixSum - k)` nikaal kar
    `res = Math.max(res, i - indx)` se maximum
    length update karte hain.
  - `map.putIfAbsent(prefixSum, i)` ka use
    crucial hai: agar koi `prefixSum` dobara
    aata hai, toh uska **purana (chhota) index**
    hi rehne diya jaata hai taaki `i - indx`
    sabse bada (`longest`) aaye.
  - Loop khatam hone par `res` return kar dete
    hain.

- **Edge Cases:**
  - Subarray index `0` se start hokar `i` par
    sum `k` de -> `0 -> -1` ke kaaran `i - (-1) = i + 1`
    sahi length aati hai.
  - Zero-sum chunks beech mein hon (jaise
    `[1, -1, 5, -2, 3]`, `k = 3`) -> `putIfAbsent`
    purana index rakhta hai, isliye zero-sum
    elements bhi length mein jud jaate hain aur
    maximum length milti hai.
  - Koi subarray sum `k` ka na ho -> `res` `0`
    return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (single pass over `N` elements +
  `O(1)` average `HashMap` lookup/`putIfAbsent`) |
  Space: `O(N)` (`map` mein at most `N + 1` distinct
  prefix sums aur unke indices store karne ke
  liye).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` (`0` se `n - 1`) ke liye
   ending index `j >= i` par loop chala kar sum
   nikalna aur `sum == k` par `j - i + 1` ka
   maximum lena (`O(N^2)`).
2. **Bottleneck:**
   Har subarray ka sum baar-baar nikalne se
   `O(N^2)` time lagta tha, aur negative numbers
   hone par sliding window se valid window shrink
   karne ka rule toot jaata tha.
3. **Optimization:**
   `prefixSum` ke saath `prefixSum - k` ka
   earliest index `putIfAbsent` se store karne
   par `i - indx` se `O(1)` mein longest valid
   subarray length mil jaati hai aur poora kaam
   `O(N)` time mein ho jaata hai.

---