## Longest Subarray With Sum 0 (Prefix Sum + HashMap)

- **Trigger (Pehchan):**
  Array mein **sum == 0** wale **sabse lambe (longest)** contiguous subarray ki length nikaalni ho (negative aur zero values bhi ho sakte hain) -> **Prefix Sum + HashMap (earliest index)**.

- **Variables:**
  - `currSum`: index `0` se `i` tak ka running sum.
  - `map`: `prefixSum -> sabse pehla index` (`0 -> -1` se initialized).
  - `maxLen`: abhi tak milne wale valid zero-sum subarray ki maximum length.

- **Core Logic:**
  - **Kaise kaam karta hai:** Agar `currSum` koi aisi value par dobara aata hai jo pehle bhi mil chuki thi (say index `prev` par), toh `prev + 1` se lekar `i` tak ke elements ne beech mein net `0` add kiya hai. Isliye `[prev + 1 .. i]` ka sum `0` hai aur length `i - prev` hoti hai.
  - **Kyun `map.put(0, -1)`:** Agar subarray bilkul index `0` se start ho aur `currSum == 0` ho jaye, toh `i - (-1) = i + 1` se poori length sahi milti hai.
  - **Kyun `!map.containsKey(currSum)`:** Hum hamesha kisi `currSum` ka **sabse purana (earliest)** index store karke rakhte hain, taaki baad mein jab wahi sum dobara mile toh `i - map.get(currSum)` **maximum** length de.

- **Edge Cases:**
  - Poora array ka sum `0` ho -> `map.put(0, -1)` ki wajah se `n` return hota hai.
  - Saare elements non-zero aur koi zero-sum subarray na ho -> `maxLen = 0` return hota hai.
  - Array mein `0` akele ho -> pehli baar `currSum` repeat hone par length `1` sahi count hoti hai.
  - Bade numbers / `int` overflow -> constraints bade hon toh `currSum` aur map key ke liye `Long` use karein.

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(N)` (`map` mein distinct prefix sums)

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` pair ka sum nikal kar `== 0` hone par max length update karna (`O(N^2)`).
2. **Bottleneck:**
   Har subarray ka sum dobara jodna padta tha, aur negative numbers ke karan sliding window bhi nahi lag sakta.
3. **Optimization:**
   Running prefix sum ko `HashMap` mein store karke repeated sum ka `O(1)` lookup mil jaata hai, jisse `O(N)` mein longest zero-sum subarray nikal aata hai.