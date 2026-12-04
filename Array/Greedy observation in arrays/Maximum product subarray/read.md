## Maximum Product Subarray

- **Trigger (Pehchan):**
  Contiguous subarray ka maximum product nikalna ho ->
  **Min-Max State Tracking** (`curMax` aur `curMin`
  dono track karna kyunki negative numbers sign flip
  karte hain).

- **Variables:**
  - `maxProd`: ab tak mila sabse bada subarray product
    (final answer).
  - `curMax`: current index par khatam hone wale
    subarray ka maximum product.
  - `curMin`: current index par khatam hone wale
    subarray ka minimum (most negative) product.
  - `temp`: `curMin` update karte waqt purane `curMax`
    ki value overwrite na ho, isliye naya `curMax`
    temporarily store karne ke liye.

- **Core Logic:**
  - `maxProd`, `curMax`, aur `curMin` ko `arr[0]` se
    start karte hain taaki negative numbers aur
    single-element arrays mein bhi sahi result aaye.
- Loop `i` (`1` se `n - 1`) par har element `arr[i]`
    ke saath 3 options dekhte hain: naya subarray `arr[i]`
    se shuru karna, pichhle `curMax` ko badhana (`arr[i] * curMax`),
    ya negative flip se `curMin` ko positive banana (`arr[i] * curMin`);
    `temp` mein naya max nikal kar `curMin` update
    karte hain aur phir `curMax = temp` set karte hain.
- Har step par `maxProd = Math.max(maxProd, curMax)` se
    global maximum product update karte hain.

- **Edge Cases:**
  - Even vs. odd negative numbers -> do negatives
    milne par `curMin` (negative) * negative element
    se naya bada positive `curMax` ban sakta hai.
- Array mein `0` aaye -> zero product todta hai, par
    naya element ya aage ke elements se fresh subarray
    shuru ho jata hai.
- Saare elements negative ya single element ho ->
    `curMax` aur `curMin` flips se sahi answer `maxProd`
    mein aa jata hai.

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
   product achanak `curMin` se ban sakta hai—isliye
   sirf ek max value rakhne se flip case miss hota
   tha.
3. **Optimization:**
   Har step par `curMax` ke saath `curMin` aur `temp`
   se sign flip `O(1)` mein handle kar liya, jisse
   poore array par single pass (`O(N)`) aur constant
   space (`O(1)`) mein answer mil jata hai.

---