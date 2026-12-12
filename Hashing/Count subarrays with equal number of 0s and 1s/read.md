## Count Subarrays with Equal `0`s and `1`s (Complete Method with `0 -> -1` and Non-Zero `-> +1`)

- **Trigger (Pehchan):**
  Binary / `0`-`1` array mein aise contiguous
  subarrays ginne hon jinmein `0`s aur `1`s ki
  sankhya **barabar** ho -> **`0 -> -1`, Otherwise
  `+1` + Prefix Sum Frequency (`map`)** (`map.put(0, 1)`
  se start karke har element par `ele == 0 ? -1 : 1`
  jodna, `count += map.getOrDefault(currSum, 0)`
  karna, aur `currSum` ki count `map` mein badhana).

- **Variables:**
  - `map`: `HashMap<Integer, Integer>` jo pehle
    aaye `currSum` values ki frequency store karta
    hai (`map.put(0, 1)` se initialized).
  - `currSum`: index `0` se current `ele` tak ka
    running sum (`0` se shuru).
  - `count`: equal `0`s aur `1`s wale subarrays ki
    kul sankhya (`0` se shuru).
  - `ele`: `arr` ke `for-each` loop mein current
    element.

- **Core Logic:**
  - `map.put(0, 1)` seed karte hain taaki index
    `0` se shuru hone wale equal-`0/1` subarrays
    (`currSum == 0`) bhi count ho sakein.
  - Har `ele` ke liye `(ele == 0) ? -1 : 1` se
    `currSum` update karte hain—is code mein `1`
    ke bajaye `else` branch `1` explicitly likha
    hai, toh agar input mein `1` ke alaawa koi
    non-zero value bhi aa jaaye toh wo bhi `+1`
    count hogi.
  - `count += map.getOrDefault(currSum, 0)` se
    jitni baar `currSum` pehle aa chuka hai, utne
    subarrays `count` mein jodte hain, phir
    `map.put(currSum, map.getOrDefault(currSum, 0) + 1)`
    se `currSum` ki count update karte hain.
  - Loop khatam hone par `count` return kar dete
    hain.

- **Edge Cases:**
  - Array index `0` se lekar kisi index tak `0`s
    aur `1`s equal hon -> `currSum == 0` banne par
    `map.put(0, 1)` ke kaaran `1` count hota hai.
  - Empty array (`arr.length == 0`) -> loop nahi
    chalega aur `count` (`0`) return hoga.
  - Sab `0`s ya sab `1`s hon -> `currSum` ek hi
    direction mein badhta/ghatta rahega, koi repeat
    nahi hoga, aur `count` `0` return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (single pass over `N` elements +
  `O(1)` average `HashMap` lookup/insert) | Space:
  `O(N)` (`map` mein at most `N + 1` distinct
  prefix sums store karne ke liye).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` ke liye ending index
   `j >= i` par nested loop chala kar `0`s aur
   `1`s ki count barabar hone par `count++`
   karna (`O(N^2)`).
2. **Bottleneck:**
   Har subarray ke elements dobara ginne se
   `O(N^2)` time lagta tha.
3. **Optimization:**
   `0 -> -1` aur `else -> +1` mapping ke saath
   prefix sum frequencies `map` mein track karne
   se single `O(N)` pass mein saare equal-`0/1`
   subarrays count ho jaate hain.

---