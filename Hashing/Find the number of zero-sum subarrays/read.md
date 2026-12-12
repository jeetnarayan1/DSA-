## Count Zero-Sum Subarrays (Prefix Sum + HashMap Frequency with `k = 0`)

- **Trigger (Pehchan):**
  Contiguous subarray ka sum **`0`** ke barabar
  ho (aur negative numbers ya `0` bhi ho sakte
  hain) aur aise zero-sum subarrays ki total
  sankhya ginni ho -> **Prefix Sum (`prefixSum`) +
  `prefixSum - 0` HashMap Frequency** (`map`
  mein `0 -> 1` seed karna, har element par
  `prefixSum += ele` karke `prefixSum - 0` ki
  frequency `res` mein add karna, aur `prefixSum`
  ki count `map` mein update karna; ye **Subarray
  Sum Equals K** ka hi `k = 0` special case hai).

- **Variables:**
  - `map`: `HashMap<Integer, Integer>` jo abhi tak
    aaye `prefixSum` values ki frequency store
    karta hai (`map.put(0, 1)` se start hota hai).
  - `prefixSum`: index `0` se current element `ele`
    tak ka running sum (`0` se shuru).
  - `res`: zero-sum subarrays ki total sankhya
    (`0` se shuru).
  - `ele`: `arr` ke `for-each` loop mein current
    element.

- **Core Logic:**
  - `map.put(0, 1)` seed karte hain taaki agar
    starting index `0` se current position tak ka
    `prefixSum` khud `0` ban jaaye (`prefixSum - 0 == 0`),
    toh `0` ki count `1` count mein jud jaaye.
  - Har `ele` ke liye `prefixSum += ele` karte hain;
    agar `map.containsKey(prefixSum - 0)` true ho
    (matlab pehle kabhi wahi `prefixSum` aaya tha,
    isliye dono positions ke beech ke elements ka
    sum `0` hai), toh `res += map.get(prefixSum - 0)`
    se utne subarrays jod lete hain.
  - Phir `map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1)`
    se current `prefixSum` ki frequency `map` mein
    update karte hain (pehle `res` update karne se
    jab ek hi `prefixSum` `c` baar aata hai, toh
    har naye occurrence par purane `c - 1` matches
    judte hain—total `c * (c - 1) / 2` pairs/subarrays).
  - Loop khatam hone par `res` return kar dete
    hain.

- **Edge Cases:**
  - Saare elements `0` hon (jaise `[0, 0, 0]`) ->
    `prefixSum` har step par `0` rehta hai (`map`
    mein `0` ki count `1 -> 2 -> 3 -> 4`), aur
    `res` mein `1 + 2 + 3 = 6` (`4C2`) zero-sum
    subarrays count hote hain.
  - Index `0` se shuru hone wala zero-sum subarray
    ho (jaise `[2, -2, 5]`) -> `i = 1` par
    `prefixSum = 0`, `map.get(0)` se `1` judta
    hai.
  - Koi zero-sum subarray na ho -> `res` `0`
    return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (single pass over `N` elements +
  `O(1)` average `HashMap` lookup/insert) | Space:
  `O(N)` (`map` mein at most `N + 1` distinct
  prefix sums store karne ke liye).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` ke liye ending index
   `j >= i` par nested loop chala kar subarray sum
   nikalna aur `sum == 0` par `res++` karna
   (`O(N^2)`).
2. **Bottleneck:**
   Har subarray ka sum dobara nikalne se `O(N^2)`
   time lagta tha.
3. **Optimization:**
   Jab bhi `prefixSum` repeat hota hai, toh do
   same prefix sums ke beech ka net change `0`
   hota hai; `HashMap` mein prefix sum frequencies
   track karne se single `O(N)` pass mein saare
   zero-sum subarrays count ho jaate hain.

---