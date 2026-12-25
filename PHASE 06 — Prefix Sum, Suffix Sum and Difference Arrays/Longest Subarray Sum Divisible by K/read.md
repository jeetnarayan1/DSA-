## Longest Subarray With Sum Divisible by K (Prefix Sum Modulo + HashMap)

- **Trigger (Pehchan):**
  Array mein aisa **sabse lamba (longest)** contiguous subarray nikaalna ho jiska **sum `k` se divisible** (`sum % k == 0`) ho (negative numbers bhi ho sakte hain) -> **Prefix Sum Remainder (`% k`) + `HashMap` (earliest index)**.

- **Variables:**
  - `sum`: index `0` se `i` tak ke running prefix sum ka **positive remainder** (`0` se `k - 1` ke beech).
  - `prefIdx`: `HashMap<Integer, Integer>` jo `remainder -> sabse pehla index` store karta hai.
  - `res`: abhi tak milne wale valid subarray ki maximum length (`0` se initialized).

- **Core Logic:**
  - **Kaise kaam karta hai:** Agar index `prev` par prefix sum ka remainder `r` tha, aur index `i` par bhi remainder wahi `r` dobara mil jaye, toh beech ke subarray `[prev + 1 .. i]` ka sum `k` ka exact multiple hoga (kyunki `r - r = 0` remainder bachta hai).
  - **Kyun `((sum + arr[i]) % k + k) % k`:** Java mein negative numbers ka `% k` negative remainder de sakta hai (jaise `-3 % 5 = -3`), jo mathematically `2` ke barabar hai. Double modulo (`+ k) % k`) usko hamesha `[0 .. k - 1]` range mein positive rakhta hai taaki HashMap mein exact match mile.
  - **Kyun `if (sum == 0) res = i + 1`:** Agar index `0` se `i` tak ka poora sum hi `k` se divisible ho jaye, toh humein peeche koi remainder dhoondhne ki zaroorat nahi—poori length `i + 1` seedha valid hai (aur kyunki `i` badh raha hai, `i + 1` hamesha ab tak ka sabse bada hi hoga).
  - **Kyun `else` mein hi `put` karte hain:** Hum kisi remainder ka **sabse pehla (earliest)** index hi save karte hain. Agar pehle se map mein hai, toh use overwrite nahi karte—taki baad mein jab wahi remainder mile toh `i - prefIdx.get(sum)` hamesha **maximum** length de.

- **Edge Cases:**
  - Negative numbers in `arr`: `((sum + arr[i]) % k + k) % k` negative remainder bug ko handle kar leta hai.
  - Poora array ya `0..i` prefix divisible by `k`: `sum == 0` branch bina `prefIdx.put(0, -1)` ke bhi `i + 1` sahi return karti hai.
  - Koi subarray divisible na ho: `res` default `0` hi return hota hai.
  - `k == 0`: modulo by zero (`ArithmeticException`) dega (valid constraints mein `k >= 1` hota hai).

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(min(N, K))` (`prefIdx` mein maximum `k` distinct remainders store ho sakte hain)

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` subarray ka sum nikal kar `sum % k == 0` check karna (`O(N^2)`).
2. **Bottleneck:**
   Har subarray ka sum dobara jodna padta tha, aur negative numbers hone ke karan sliding window bhi nahi lag sakta.
3. **Optimization:**
   Running sum ki jagah sirf uska modulo `k` remainder track karke `HashMap` se `O(1)` lookup mil jaata hai, jisse `O(N)` mein longest divisible subarray nikal aata hai.