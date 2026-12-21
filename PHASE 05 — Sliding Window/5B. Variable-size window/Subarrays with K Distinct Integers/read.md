## Count Subarrays With Exactly K Distinct Elements (Variable-Size Sliding Window + Frequency Array + At-Most Trick)

- **Trigger (Pehchan):**
  Array mein **exact `k` distinct elements** wale contiguous subarrays ki count nikaalni ho -> **AtMost(k) - AtMost(k - 1)** with variable-size sliding window (`j` left, `i` right) and `int[n + 1]` frequency array.

- **Core Logic:**
  - **Idea:** Direct sliding window exact `k` distinct count nahi de sakta kyunki window expand/shrink hone par distinct count ek-sided monotonic nahi rehta; isliye `atMost(k) - atMost(k - 1)` se exact count nikaalte hain.
  - **Update / Condition:** `i` aage badhate hue `arr[i]` ka count `freq` mein badhate hain (`freq[arr[i]] == 0` par `k--` se budget ghataate hain); jab `k < 0` ho toh `j` se shrink karte hain (`freq[arr[j]] == 0` par `k++`).
  - **Stop / Return:** Har valid step par `i` par khatam hone wale `i - j + 1` subarrays `numOfSub` mein jodte hain (`k < 0` par `0` return).

- **Edge Cases:**
  - `arr[i] > n` ya negative values -> `new int[n + 1]` mein `ArrayIndexOutOfBoundsException` aa sakta hai (unbounded/negative values ke liye `HashMap` use karein).
  - `k == 0` -> `atMost(0) - atMost(-1)` se `0` return hota hai.

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(N)`

### The "Why" Check
1. **Brute Force:**
   Har `(j, i)` subarray ke distinct elements ginna aur `== k` hone par count badhana (`O(N^2)` / `O(N^3)`).
2. **Bottleneck:**
   Har subarray ke liye distinct count dobara nikalne aur `HashMap` hashing overhead se time lagta tha.
3. **Optimization:**
   `atMost(k) - atMost(k - 1)` ke saath `freq[n + 1]` array use karke `O(N)` time aur `O(1)`-style fast array lookups mein saare valid subarrays count kar liye.