## Count Subarrays With At Most K Distinct Elements

- **Trigger (Pehchan):**
  Array mein **at most `k` distinct elements** wale subarrays ki count chahiye -> **Variable-Size Sliding Window + Frequency `HashMap`**.

- **Core Logic:**
  - `j` se `arr[j]` ka count `map` mein badhate hain; `map.size() > k` ho toh `i` se left element ghataate hain (count `0` hone par key remove).
  - Har valid window `[i..j]` ke liye `j - i + 1` subarrays (jo `j` par end hote hain) `count` mein jodte hain.
  - Exact `k` distinct ke liye `countAtMostK(arr, k) - countAtMostK(arr, k - 1)` use karte hain.

- **Edge Cases:**
  - `k <= 0` -> `map.size() > k` hote hi `i` aage badhega, `count` `0` rahega.
  - `k >=` total distinct elements -> window shrink nahi hogi, `n * (n + 1) / 2` aayega.

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(N)`

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` subarray ke distinct elements ginna aur `<= k` par count badhana (`O(N^2)` / `O(N^3)`).
2. **Bottleneck:**
   Har subarray ke liye frequency/set dobara banana padta tha.
3. **Optimization:**
   Sliding window ke saath `j - i + 1` se har right end ke saare valid subarrays `O(1)` mein count ho jaate hain.

---