## Subarray With Given Sum K — 1-Based Indices (Prefix Sum + HashMap)

- **Trigger (Pehchan):**
  Array mein **sum `k`** wale subarray ke **1-based `[start, end]` indices** chahiye (negative/zero values bhi ho sakte hain) -> **Prefix Sum + HashMap**.

- **Variables:**
  - `currSum`: `0` se `i` tak ka running sum (`long`).
  - `map`: `prefixSum -> earliest index` (`0L -> -1` se start).
  - `needed`: `currSum - k` (jo purana prefix sum milna chahiye).

- **Core Logic:**
  - **Kaise kaam karta hai:** Har index `i` par `currSum` mein `arr[i]` jodte hain. Agar `arr[l..i]` ka sum `k` hai, toh `currSum - prefix[l-1] = k` hoga—matlab `needed = currSum - k` pehle kabhi aaya tha.
  - **Kyun `map.put(0L, -1)`:** Agar subarray bilkul index `0` se start ho raha hai (`currSum == k`), toh `needed = 0` map mein milna chahiye; uska `-1` aage chalkar `start = -1 + 2 = 1` (1-based index `1`) banata hai.
  - **Kyun `start = map.get(needed) + 2` aur `end = i + 1`:** `map` mein `l-1` (0-based) store hai, toh `l` (0-based) hua `prev + 1`, aur 1-based ke liye `+1` aur -> `prev + 2`; `i` ka 1-based `i + 1`.
  - **Kyun `!map.containsKey(currSum)`:** Sabse pehla (earliest) index rakhna zaroori hai taaki subarray valid rahe; baad wala overwrite karega toh galat/shorter boundary aa sakti hai.

- **Edge Cases:**
  - Index `0` se start hone wala subarray (`0L -> -1` handles it).
  - Negative/zero values & large sums (`long` + `HashMap` handles it; sliding window fail hoga).
  - Match nahi mila -> `[-1]`.

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(N)`

### The "Why" Check
1. **Brute Force:** Har `(i, j)` pair ka sum nikal kar `== k` check karna (`O(N^2)`).
2. **Bottleneck:** Har range ka sum dobara jorna padta tha.
3. **Optimization:** Prefix sum ke difference ko `HashMap` se `O(1)` lookup mein badal diya.