## Maximum Circular Subarray Sum

- **Trigger (Pehchan):**
  Circular array (jahan end se start wrap around ho
  sakta hai) mein contiguous subarray ka maximum sum
  nikalna ho -> **Kadane's Algorithm + Total Minus
  Minimum Subarray** (normal max aur wrap-around max
  ka comparison).

- **Variables:**
  - `totalSum`: poore array ke sabhi elements ka total
    sum.
  - `currMaxSum`: current index par khatam hone wale
    subarray ka running maximum sum.
  - `maxSum`: normal (non-circular) subarray ka ab tak
    ka sabse bada sum.
  - `currMinSum`: current index par khatam hone wale
    subarray ka running minimum sum.
  - `minSum`: ab tak mila sabse chhota (most negative)
    subarray sum.
  - `normalSum`: bina wrap-around ke maximum subarray
    sum.
  - `circularSum`: wrap-around karke banne wale
    subarray ka maximum sum.

- **Core Logic:**
  - Ek hi pass mein har element ko `totalSum` mein
    jodte hain, aur saath hi Kadane ke logic se
    `currMaxSum` (`maxSum`) aur `currMinSum` (`minSum`)
    dono track karte hain.
  - Wrap-around subarray ka sum nikalne ka idea ye hai
    ki agar beech ka sabse chhota tukda (`minSum`)
    poore `totalSum` mein se nikal diya jaye, toh
    baaki bache elements circular max sum
    (`circularSum = totalSum - minSum`) dete hain.
  - Agar saare elements negative hon (`totalSum == minSum`),
    toh `circularSum` zero ban jayega jo galat empty
    subarray ko darshata hai—isliye aise case mein
    `normalSum` hi return karte hain, warna dono mein
    se bada sum (`normalSum` ya `circularSum`) return
    karte hain.

- **Edge Cases:**
  - Saare elements negative hon (jaise `[-8, -3, -6]`)
    -> `totalSum == minSum` hoga, isliye `circularSum`
    (`0`) ignore karke `normalSum` (`-3`) return hoga.
  - Sabhi elements positive hon -> `minSum` sabse
    chhota positive subarray hoga aur `circularSum`
    bhi valid value dega, par max sum `normalSum`
    (`totalSum`) hoga.
  - Array mein sirf 1 element ho -> `normalSum` aur
    `circularSum` dono wahi element honge, wahi
    return hoga.

- **Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har starting index se circularly `N` length tak ke
   subarrays banakar unka sum nikalna (`O(N^2)`).
2. **Bottleneck:**
   Har index se wrap-around subarrays ko alag-alag
   generate aur sum karne se kaam repeat ho raha tha.
3. **Optimization:**
   Circular sum ko `totalSum - minSum` mein badal kar
   ek hi single pass mein max subarray aur min
   subarray dono nikal liye, jisse time `O(N)` aur
   space `O(1)` ho gaya.

---