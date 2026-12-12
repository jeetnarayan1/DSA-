## Count Subarrays with Sum Equals K (Prefix Sum + HashMap Frequency)

- **Trigger (Pehchan):**
  Contiguous subarray ka sum exactly `k` ke barabar
  ho (aur array mein negative numbers ya `0` bhi ho
  sakte hain, isliye sliding window kaam nahi karegi)
  aur aise subarrays ki total count nikalni ho ->
  **Prefix Sum (`currSum`) + `currSum - k` HashMap
  Lookup** (`map` mein `0 -> 1` seed karna, har
  element par `currSum += ele` karke `currSum - k`
  ki frequency `res` mein add karna, aur `currSum`
  ki count `map` mein update karna).

- **Variables:**
  - `map`: `HashMap<Integer, Integer>` jo abhi tak
    aaye `prefix sum` values ki frequency store
    karta hai (`map.put(0, 1)` se start hota hai).
  - `res`: sum `k` wale total contiguous subarrays
    ki sankhya (`0` se shuru).
  - `currSum`: index `0` se current element `ele`
    tak ka running prefix sum (`0` se shuru).
  - `ele`: `arr` ke `for-each` loop mein current
    element.

- **Core Logic:**
  - `map.put(0, 1)` isliye rakhte hain taaki agar
    starting index `0` se lekar kisi current index
    tak ka `currSum` khud hi `k` ke barabar ho
    (`currSum - k == 0`), toh `0` ki count `1`
    turant match ho jaaye.
  - Har `ele` ke liye `currSum += ele` badhate hain;
    agar `map.containsKey(currSum - k)` true ho
    (matlab pehle koi aisa prefix sum `currSum - k`
    aaya tha jiske baad ke elements ka sum `k` hai),
    toh `res += map.get(currSum - k)` se utne
    subarrays count mein jod lete hain.
  - Phir `map.put(currSum, map.getOrDefault(currSum, 0) + 1)`
    se current `currSum` ki frequency `map` mein
    update karte hain (pehle `res` update karne se
    `k == 0` ke case mein empty/self mismatch se
    bachav rehta hai).
  - Loop khatam hone par `res` return kar dete
    hain.

- **Edge Cases:**
  - Subarray index `0` se start hokar sum `k`
    de -> `map.put(0, 1)` ke kaaran `currSum - k == 0`
    par `1` add hota hai.
  - Negative numbers ya `0` array mein hon ->
    prefix sum ghat/badh sakta hai aur `0` se
    multiple subarrays ban sakte hain; `HashMap`
    frequency dono ko handle karta hai.
  - Koi subarray sum `k` ka na ho -> `res` `0`
    return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (single pass over `N` elements +
  `O(1)` average `HashMap` lookup/insert) | Space:
  `O(N)` (`map` mein at most `N + 1` distinct
  prefix sums store karne ke liye).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` (`0` se `n - 1`) ke liye
   ending index `j >= i` par nested loop chala
   kar subarray sum nikalna aur `sum == k` par
   `res++` karna (`O(N^2)` ya `O(N^3)`).
2. **Bottleneck:**
   Har subarray ka sum dobara jodne se `O(N^2)`
   time lagta tha, aur negative numbers hone par
   two-pointer / sliding window se monotonic
   shrink/expand rule toot jaata tha.
3. **Optimization:**
   Running `currSum` ke saath `currSum - k` ka
   `O(1)` frequency lookup karne se negative numbers
   ke saath bhi `O(N)` time mein saare valid
   subarrays count ho jaate hain.

---