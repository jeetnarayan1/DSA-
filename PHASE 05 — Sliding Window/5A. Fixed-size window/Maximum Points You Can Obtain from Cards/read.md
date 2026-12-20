## Maximum Points You Can Obtain From Cards (Fixed-Size Sliding Window Over Ends)

- **Trigger (Pehchan):**
  Array ke dono ends (left ya right) se total `k` cards utha kar **maximum sum** nikalna ho -> **Fixed-Size Sliding Window (`lSum` + `rSum`)**.

- **Core Logic:**
  - Shuru mein left ke `k` cards ka sum (`lSum`) le kar `maxSum` set karte hain.
  - Ek-ek card left se hatate (`lSum -= cardPoints[i]`) aur right se jodte (`rSum += cardPoints[rIndx]`) hain, har step mein `maxSum` update karte hain.
  - Isse `k` size ki har possible `(left + right)` combination check ho jaati hai.

- **Edge Cases:**
  - `k == cardPoints.length` -> poore array ka sum return hota hai (`lSum` becomes `0`, `rSum` becomes total sum).
  - `k == 1` -> `Math.max(cardPoints[0], cardPoints[n - 1])` return hota hai.

- **Time & Space Complexity:**
  Time: `O(K)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har `(leftCount, rightCount)` split (`0` se `k`) ke liye left aur right se alag-alag sum nikalna (`O(K^2)`).
2. **Bottleneck:**
   Har split mein pehle se jode gaye boundary elements ko dobara add karna padta tha.
3. **Optimization:**
   Left window ko shrink aur right end ko expand karte hue `lSum + rSum` slide karne se `O(K)` time mein max score mil jaata hai.