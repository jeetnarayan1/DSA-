## Count Subarrays With Exact Sum K — Non-Negative Values (Sliding Window + At-Most Trick)

- **Trigger (Pehchan):**
  Non-negative array mein **exact sum == target** wale subarrays ginne hon -> **AtMost(target) - AtMost(target - 1)** with variable-size sliding window (`i`, `j`).

- **Core Logic:**
  - Exact sum ke liye `atMost(target) - atMost(target - 1)` nikaalte hain (kyunki monotonic window direct exact count nahi deti).
  - Har `i` ke liye `j` ko tab tak aage badhate hain jab tak `currSum + arr[j] <= k` rahe, aur `j - i` subarrays add karte hain.
  - `i` ko 1 step aage badhaate waqt `currSum -= arr[i]` karke next start try karte hain; `k < 0` par `0` return hota hai.

- **Edge Cases:**
  - `target == 0` -> `target - 1 = -1` par `number(arr, -1)` `0` return karega, sirf `0`-sum subarrays ginenge.
  - Array mein negative numbers hon -> `currSum + arr[j] <= k` monotonicity tootegi; wahan Prefix Sum + HashMap use hota hai.

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` subarray ka sum nikal kar `== target` hone par count badhana (`O(N^2)` / `O(N^3)`).
2. **Bottleneck:**
   Exact sum ke liye window kab expand/shrink karni hai ye ek-sided nahi hota, aur brute force har subarray ko dobara jorta hai.
3. **Optimization:**
   Non-negative array par `atMost(k)` sliding window se `O(N)` time mein monotonic count milta hai aur subtraction se exact `target` count aa jaata hai.