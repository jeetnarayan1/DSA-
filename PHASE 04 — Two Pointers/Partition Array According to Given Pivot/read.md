## Partition Array According to Given Pivot (Two-Pass / Dual-End Write Pointers + Fill Pivot)

- **Trigger (Pehchan):**
  Array (`arr`) ke elements ko `pivot` ke comparison
  mein teen groups mein rearrange karna ho—pehle
  `pivot` se **chhote (`< pivot`)** elements,
  beech mein **`pivot` ke barabar (`== pivot`)**
  elements, aur aakhir mein `pivot` se **bade
  (`> pivot`)** elements—saath hi `< pivot` aur
  `> pivot` elements ka relative order bhi
  maintain rahe -> **New Result Array + Dual-End
  Write Pointers (`left` aur `right`) + Fill Middle
  With `pivot`** (`i` left se aur `j` right se
  scan karke `< pivot` ko `ans[left++]` mein aur
  `> pivot` ko `ans[right--]` mein rakhna, aur
  baaki `left <= right` positions mein `pivot`
  bharna).

- **Variables:**
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `ans`: output array of size `n` jisme `< pivot`,
    `pivot`, aur `> pivot` elements arranged
    hote hain.
  - `left`: `ans` mein agla `< pivot` element
    rakhne ka write pointer (`0` se shuru hokar
    aage badhta hai).
  - `right`: `ans` mein agla `> pivot` element
    rakhne ka write pointer (`n - 1` se shuru
    hokar peeche aata hai).
  - `i`: input array `arr` ko left-to-right
    (`0` se `n - 1`) scan karne wala read index.
  - `j`: input array `arr` ko right-to-left
    (`n - 1` se `0`) scan karne wala read index.

- **Core Logic:**
  - `ans = new int[n]` banate hain aur `left = 0`,
    `right = n - 1`, `i = 0`, `j = n - 1` set
    karte hain.
  - `while (i < n && j >= 0)` loop mein dono
    ends se scan karte hain:
    - `i` left-to-right chalta hai: agar `arr[i] < pivot`
      ho, toh `ans[left++] = arr[i]` se `ans` ke
      start mein relative order ke saath store
      karte hain.
    - `j` right-to-left chalta hai: agar `arr[j] > pivot`
      ho, toh `ans[right--] = arr[j]` se `ans` ke
      end mein place karte hain (dhyaan rahe:
      `j` right-to-left chalne ke kaaran `> pivot`
      elements end se peeche ki taraf bhare jaate
      hain, isliye unka order reverse/right-aligned
      aata hai; agar exact relative order chahiye
      toh `arr[i] > pivot` ko bhi left-to-right
      pass mein collect karna behtar hota hai).
    - Har step mein `i++` aur `j--` karte hain.
  - Pehle loop ke baad `left` se `right` tak ki
    saari bachi hui jagah `pivot` ki hoti hai,
    isliye `while (left <= right) ans[left++] = pivot;`
    se unmein `pivot` bhar dete hain.
  - Aakhir mein `ans` return kar dete hain.

- **Edge Cases:**
  - `pivot` array mein ek bhi baar na ho -> `left <= right`
    wale positions tab bhi `pivot` se bhar jaate
    hain (kyunki `ans` mein `< pivot` aur `> pivot`
    ke beech ki jagah `pivot` ke liye reserved
    maani gayi hai).
  - Saare elements `< pivot` ya saare `> pivot`
    hon -> `left` aur `right` cross kar jaate
    hain, `while (left <= right)` nahi chalta, aur
    `ans` return hota hai.
  - Negative numbers, `0`, ya duplicate values
    `arr` aur `pivot` mein hon -> `<`, `>`, aur
    `<=` comparisons unhe handle karte hain.

- **Time & Space Complexity:**
  Time: `O(N)` (first `while` loop `N` steps
  chalta hai aur second fill loop at most `N`
  elements bharta hai) | Space: `O(N)` (`ans`
  output array of size `n` ke liye).

### The "Why" Check
1. **Brute Force / Extra Lists:**
   Teen alag `ArrayList`s (`less`, `equal`,
   `greater`) banakar `arr` ke elements unmein
   daalna aur phir ek-ek karke `ans` mein copy
   karna (`O(N)` time, `O(N)` extra space).
2. **Bottleneck:**
   Teen alag lists aur multiple copy loops ki
   jagah single result array `ans` mein directly
   dono ends se fill karke `pivot` bharna zyada
   compact hota hai (halanki `j` ko `n - 1` se
   `0` chalane par `> pivot` ka order reverse ho
   jaata hai).
3. **Optimization:**
   `ans` array par `left` aur `right` write
   pointers se `< pivot` aur `> pivot` rakh kar
   baaki `left..right` mein `pivot` bharne se
   `O(N)` time mein partition ho jaata hai.