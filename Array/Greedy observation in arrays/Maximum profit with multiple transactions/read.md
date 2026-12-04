## Best Time to Buy and Sell Stock II (Multiple Transactions)

- **Trigger (Pehchan):**
  Prices array mein multiple buy/sell transactions
  (same day sell karke naya buy allowed, par ek time
  par ek hi stock hold kar sakte hain) se maximum
  total profit nikalna ho -> **Greedy Adjacent Gain
  Summation** (har upward price step ka gain add
  karna).

- **Core Logic:**
  - `maxProfit` ko `0` se initialize karte hain.
  - Loop `i` (`1` se `n - 1`) par har consecutive din
    ki comparison karte hain: agar `prices[i] > prices[i - 1]`
    hai toh profit `prices[i] - prices[i - 1]` nikal kar
    `maxProfit` mein add kar dete hain.
  - Kyunki continuous rise mein `(p2 - p1) + (p3 - p2)`
    hamesha `p3 - p1` ke barabar hota hai, har
    positive consecutive difference jodne se peaks aur
    valleys ka total gain automatically mil jata hai.

- **Edge Cases:**
  - Prices hamesha ghat rahe hon (jaise
    `[5, 4, 3, 2]`) -> `prices[i] > prices[i - 1]`
    kabhi true nahi hoga, `0` return hoga.
  - Array empty ya single-element ho (`n <= 1`) ->
    loop nahi chalega, `0` return hoga.
  - Equal consecutive prices (`prices[i] == prices[i - 1]`)
    -> `0` gain add hoga, koi issue nahi.

- **Complexity:**
  Time: `O(N)` (single pass `1` se `n - 1`) | Space:
  `O(1)` (sirf `maxProfit` aur `profit` variables use
  hue hain)

### The "Why" Check
1. **Brute Force:**
   Recursion / DP se har din par `buy`, `sell`, ya
   `skip` ke sabhi combinations explore karke maximum
   profit nikalna (`O(2^N)` brute force recursion, ya
   `O(N)` DP with state).
2. **Bottleneck:**
   Har rising segment ke beech ke intermediate days
   par alag-alag buy/sell split karne ke multiple
   paths try karne padte the, jabki har upward
   increment independent gain de raha tha.
3. **Optimization:**
   Jab bhi price badhe (`prices[i] > prices[i - 1]`),
   usi chhote step ka profit add kar lene se DP states
   ki zaroorat nahi padti aur solution single pass
   `O(N)` mein aa jata hai.

---