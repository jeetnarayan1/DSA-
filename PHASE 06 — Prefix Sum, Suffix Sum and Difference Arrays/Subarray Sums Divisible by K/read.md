## Count Subarrays With Sum Divisible by K (Prefix Sum Modulo + Frequency HashMap)

- **Trigger (Pehchan):**
  Array mein aise **kitne (count)** contiguous subarrays hain jinka **sum `k` se divisible** (`sum % k == 0`) ho (negative numbers aur zeros bhi ho sakte hain) -> **Prefix Sum Remainder (`% k`) + `HashMap` (`remainder -> frequency`)**.

- **Variables:**
  - `sum`: index `0` se `i` tak ke running prefix sum ka **positive remainder** (`0` se `k - 1` ke beech).
  - `map`: `HashMap<Integer, Integer>` jo batata hai ki abhi tak kaunsa remainder **kitni baar** aa chuka hai (`0 -> 1` se initialized).
  - `res`: valid subarrays ki total count.

- **Core Logic:**
  - **Intuition (Kaise kaam karta hai):** Agar index `i` par current prefix sum ka remainder `r` aaya, aur pehle bhi kisi `p` index par remainder wahi `r` aa chuka hai, toh beech ke subarray `[p + 1 .. i]` ka sum `k` se exact divisible hoga (kyunki `r - r = 0` remainder bachta hai).
  - **Kyun `res += map.get(sum)` (Length wale question se farq):** Longest subarray mein sirf *pehla* index chahiye tha taaki length max mile; par yahan **count** chahiye. Agar wahi remainder pehle `3` baar aa chuka hai, toh current index `i` par khatam hone wale `3` alag-alag valid subarrays banenge—isliye uski poori frequency `res` mein add karte hain.
  - **Kyun `map.put(0, 1)`:** Agar index `0` se `i` tak ka poora prefix sum hi `k` se divisible ho jaye (`sum == 0`), toh usse 1 valid subarray count hona chahiye. `0 -> 1` pehle se rakhne se `map.get(0)` seedha `1` add kar deta hai bina alag `if (sum == 0)` likhe.
  - **Kyun `((sum + arr[i]) % k + k) % k`:** Java mein negative numbers ka `% k` negative remainder de sakta hai (jaise `-3 % 5 = -3`), jabki `2` aur `-3` mod `5` mein ek hi remainder hain. Double modulo (`+ k) % k`) remainder ko hamesha `[0 .. k - 1]` range mein positive rakhta hai taaki HashMap mein exact match mile.
  - **Update Order:** Pehle `if (map.containsKey(sum))` se purani frequency `res` mein jodte hain, aur **uske baad** `map` mein current remainder ka count `+1` karte hain (taaki current index khud ko apne saath pair na kare).

- **Edge Cases:**
  - Negative elements in `arr`: `((sum + arr[i]) % k + k) % k` negative remainder mismatch ko handle karta hai.
  - Prefix `0..i` khud divisible ho: `map.put(0, 1)` ki wajah se wo bhi sahi count hota hai.
  - Array mein saare `0` hon: har step par remainder `0` aayega aur frequency `1, 2, 3...` judkar total `n * (n + 1) / 2` subarrays banenge.
  - `k == 0`: modulo by zero (`ArithmeticException`) aayega (problem constraints mein usually `k >= 1` hota hai).

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(min(N, K))` (`map` mein maximum `k` distinct remainders hi store ho sakte hain)

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` subarray ka sum nikal kar `sum % k == 0` check karna (`O(N^2)`).
2. **Bottleneck:**
   Har subarray ka sum dobara jodna padta tha, aur negative numbers ke karan sliding window bhi nahi lag sakta.
3. **Optimization:**
   Running sum ki jagah uska modulo `k` remainder aur uski frequency `HashMap` mein rakh kar `O(1)` lookup se `O(N)` time mein saare divisible subarrays count kar liye.