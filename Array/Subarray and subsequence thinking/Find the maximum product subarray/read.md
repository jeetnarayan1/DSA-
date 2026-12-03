## Maximum Product Subarray

- **Trigger (Pehchan):**
  Contiguous subarray ka maximum product nikalna ho ->
  **Min-Max State Tracking** (negatives flip sign,
  isliye `curMax` ke saath `curMin` bhi track karna
  padta hai; alternative mein **Prefix & Suffix
  Product** bhi lagta hai).

- **Core Logic:**
  - `maxProd`, `curMax`, aur `curMin` ko `arr[0]` se
    initialize karte hain taaki negative numbers ya
    single-element arrays bhi handle hon.
  - Loop `i` (`1` se `n - 1`) par har element `arr[i]`
    ke saath 3 candidates bante hain: naya subarray
    shuru karna (`arr[i]`), pichhle `curMax` ko badhana
    (`arr[i] * curMax`), ya negative flip se `curMin`
    ko positive banana (`arr[i] * curMin`).
  - `temp` mein naya max nikal kar `curMin` update
    karte hain (purane `curMax` ke saath), phir `curMax`
    ko `temp` set karke `maxProd` update karte hain.

- **Edge Cases:**
  - Negative numbers ka even vs. odd count -> do
    negatives milne par `curMin` (negative) * negative
    `arr[i]` se naya bada positive `curMax` ban sakta
    hai.
  - Array mein `0` aaye -> `0` product ko todta hai,
    par `arr[i]` (`0`) ya aage aane wale non-zero
    element se naya subarray fresh start ho jata hai.
  - Single element ya saare negative (jaise `[-2, -3]`)
    -> `curMin` `-2` se `-3` par `6` banakar `maxProd`
    `6` dega.

- **Complexity:**
  Time: `O(N)` (single loop `1` se `n - 1`) | Space:
  `O(1)` (sirf `maxProd`, `curMax`, `curMin`, aur
  `temp` variables use hue hain)

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` subarray ke liye loop chala kar
   product nikalna aur `maxProd` compare karna
   (`O(N^2)` ya `O(N^3)`).
2. **Bottleneck:**
   Har subarray ka product dobara multiply ho raha
   tha, aur negative number aane par sabse bada
   product achanak sabse chhote (`curMin`) se ban
   sakta hai—isliye sirf ek max value rakhne se
   information miss hoti thi.
3. **Optimization:**
   Har index par `curMax` aur `curMin` dono track
   karne se negative sign flips `O(1)` mein handle ho
   jate hain, jisse poora array ek hi pass (`O(N)`)
   mein solve ho jata hai.

---