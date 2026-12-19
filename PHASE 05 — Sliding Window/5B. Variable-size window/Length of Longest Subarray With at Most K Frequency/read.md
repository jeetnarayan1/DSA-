## Longest Subarray With At Most K Frequency of Each Element (Variable-Size Sliding Window + Frequency Map)

- **Trigger (Pehchan):**
  Array (`nums`) mein aise contiguous subarray ki **maximum length** (`res`) nikaalni ho jisme **har element ki frequency at most `k`** (`<= k`) ho (LeetCode 2958) -> **Variable-Size Sliding Window (`i`, `j`) + Frequency `HashMap`**.

- **Core Logic:**
  - `j` se `nums[j]` ki frequency `map` mein badhate hain aur `i` se window ko shrink karte hain jab tak `map.get(nums[j]) > k` rahe.
  - Har valid window par `res = Math.max(res, j - i + 1)` update karte hain.
  - Note: `map.put(nums[i], map.get(nums[i]) - 1)` ke baad `0` hone par key remove nahi ki gayi hai (safe hai kyunki check `map.get(nums[j]) > k` par hai, par `HashMap` mein stale `0` entries reh jaati hain).

- **Edge Cases:**
  - `k <= 0` ho -> `map.get(nums[j]) > k` har step mein true hoga, `i` aage badhega, aur `res` `0` rahega.
  - Sabhi elements ki frequency `<= k` ho -> window kabhi shrink nahi hogi aur `res = n` return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(N)` (distinct elements ke liye `map`).

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` subarray ke liye frequency map/count check karke `<= k` hone par length ka maximum lena (`O(N^2)` / `O(N^3)`).
2. **Bottleneck:**
   Har naye subarray ke liye element frequencies dobara ginne se kaam repeat hota tha.
3. **Optimization:**
   Ek sliding window aur `HashMap` se `nums[j]` add aur `nums[i]` decrement karke `O(N)` time mein max valid length mil jaati hai.