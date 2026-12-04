## Maximum Subarray Sum (Kadane's Algorithm)

- **Trigger (Pehchan):**
  Contiguous subarray ka maximum sum `O(N)` time mein
  nikalna ho (positive, zero, aur negative numbers ke
  saath) -> **Kadane's Algorithm**.

- **Variables:**
  - `maxEnding`: current index par khatam hone wale best
    subarray ka running sum.
  - `res`: ab tak mila sabse bada subarray sum (final
    answer).

- **Core Logic:**
  - `maxEnding` ko `0` aur `res` ko pehle element se
    shuru karte hain taaki saare negative numbers hone
    par bhi sahi result mile.
  - Har step par current subarray sum `maxEnding` mein
    agla element jodte hain; agar naya element akela
    `maxEnding` ke saath judne se bada hai (matlab
    purana `maxEnding` negative tha), toh `maxEnding`
    ko naye element par set karke naya subarray shuru
    karte hain.
  - Har step ke baad `res` ko update karte hain taaki
    global maximum sum track ho sake.

- **Edge Cases:**
  - Saare elements negative hon -> `maxEnding` naye
    element par reset hota rahega aur `res` sabse bade
    (least negative) sum ko return karega.
  - Array mein sirf 1 element ho -> wahi element
    answer ke roop mein return hoga.
  - Array empty ho -> input non-empty maana jata hai.

- **Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har possible subarray ka sum alag-alag loops se
   nikalna (`O(N^3)` ya `O(N^2)`).
2. **Bottleneck:**
   Purana negative running sum aage ke elements mein
   jodne se total hamesha kam hi hota tha, phir bhi
   usko carry kiya ja raha tha.
3. **Optimization:**
   Jab `maxEnding` negative ho jaye toh use drop
   karke naye element se fresh start lene se extra
   loops hat jate hain aur time `O(N)` ho jata hai.

---