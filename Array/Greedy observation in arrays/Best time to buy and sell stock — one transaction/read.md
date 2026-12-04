## Best Time to Buy and Sell Stock (Single Transaction)

- **Trigger (Pehchan):**
  Prices array mein ek buy aur ek sell (buy hamesha
  sell se pehle) se maximum profit nikalna ho ->
  **Running Minimum (`minPrice`) / Prefix Min
  Tracking** (har current day ko sell day maankar
  ab tak ka sabse sasta buy price check karna).

- **Core Logic:**
  - `minPrice` ko pehle din ke price `arr[0]` par
    set karte hain aur `maxProfit` ko `0` se start karte
    hain (no-profit trade bhi valid hai).
  - Loop `i` (`1` se `n - 1`) par agar `arr[i] < minPrice`
    hai toh sasta buy price mil gaya—`minPrice` update
    karte hain (isi din sell karke profit nahi banega).
  - Warna `arr[i]` ko sell price maankar profit
    `arr[i] - minPrice` nikalte hain aur `maxProfit` ko
    `Math.max(maxProfit, arr[i] - minPrice)` se update
    karte hain.

- **Edge Cases:**
  - Prices continuously gir rahe hon (jaise
    `[7, 6, 4, 3, 1]`) -> `minPrice` update hota
    rahega, `maxProfit` `0` hi rahega aur `0` return
    hoga.
  - Sirf 1 element ho (`[5]`) -> loop nahi chalega,
    `0` return hoga.
  - Array empty ho (`n == 0`) -> `arr[0]` par
    `ArrayIndexOutOfBoundsException` aayega (isliye
    non-empty input assumed hota hai).

- **Complexity:**
  Time: `O(N)` (single pass `1` se `n - 1`) | Space:
  `O(1)` (sirf `maxProfit` aur `minPrice` variables use
  hue hain)

### The "Why" Check
1. **Brute Force:**
   Har buy day `i` (`0` se `n - 1`) aur uske baad ke
   har sell day `j` (`i + 1` se `n - 1`) ke liye
   `arr[j] - arr[i]` check karke max profit nikalna
   (`O(N^2)`).
2. **Bottleneck:**
   Har naye buy day `i` ke liye aage ke saare days
   `j` ko dobara scan karna pad raha tha, jabki kisi
   sell day `i` ke liye hume bas `0` se `i - 1` tak ka
   sabse kam price chahiye hota hai.
3. **Optimization:**
   Ek hi pass mein `minPrice` track karne se har day
   par best past buy price `O(1)` mein mil jata hai,
   jisse time `O(N^2)` se `O(N)` ho gaya.

---