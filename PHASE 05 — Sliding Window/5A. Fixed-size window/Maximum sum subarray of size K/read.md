## Maximum Subarray Sum of Size K (Fixed-Size Sliding Window — Exact Window Check)

- **Trigger (Pehchan):**
  Array (`arr`) mein **exact `k` length** (`subarray of size k`) ke contiguous subarray ka **maximum sum** nikalna ho, aur negative sums bhi properly handle karne hon (`Integer.MIN_VALUE` initialization ke saath) -> **Fixed-Size Sliding Window (`i`, `j` pointers with `len == k` Check)** (`sum += arr[j]` karke `len = j - i + 1` nikalna; jab `len == k` ho tab `maxSum` update karna, `sum -= arr[i]` se left element hatana, `i++` karna, aur har step mein `j++` badhana).

- **Variables:**
  - `n`: input array `arr` ki length (`arr.length`).
  - `i`: sliding window ka left/start pointer (`0` se shuru hota hai, window size `k` maintain karne ke liye `len == k` ke baad aage badhta hai).
  - `j`: sliding window ka right/end pointer (`0` se shuru hokar `n - 1` tak array scan karta hai).
  - `sum`: current window `[i .. j]` ke elements ka running sum (`0` se shuru).
  - `maxSum`: abhi tak milne wala maximum subarray sum (`Integer.MIN_VALUE` se initialize taaki all-negative arrays ka bhi exact maximum sum mil sake).
  - `len`: current window `[i .. j]` ki length `j - i + 1`.

- **Core Logic:**
  - `i = 0`, `j = 0`, `sum = 0`, aur `maxSum = Integer.MIN_VALUE` set karke `while (j < n)` loop chalate hain.
  - Har iteration mein pehle `sum += arr[j]` se current element `arr[j]` window mein jodte hain aur `int len = j - i + 1` nikaalte hain.
  - Jab `len == k` hota hai (matlab window mein ab poore `k` elements aa chuke hain):
    - `maxSum = Math.max(sum, maxSum)` se current `k`-sized window ka sum `maxSum` se compare karke update karte hain.
    - Agli iteration mein window size `k` banaye rakhne ke liye `sum -= arr[i]` se leftmost element hatate hain aur `i++` karte hain.
  - Har step ke aakhir mein `j++` karke right pointer aage badhate hain.
  - Loop khatam hone par `maxSum` return kar dete hain.

- **Edge Cases:**
  - Saare elements negative hon (jaise `arr = [-5, -2, -8]`, `k = 2`) -> `maxSum = Integer.MIN_VALUE` se start hone ke kaaran `maxSum` sahi negative max (`-7`) return karega, `0` nahi.
  - `k == 1` ho -> pehle hi step (`j = 0, i = 0`) par `len == 1` hoga, `maxSum` update hoga, `arr[0]` subtract hoga, aur `i++` hoga; har single element ka max aayega.
  - `k == n` ho -> `len == n` sirf `j == n - 1` par true hoga, `sum` poore array ka sum hoga, aur wahi `maxSum` banega.

- **Time & Space Complexity:**
  Time: `O(N)` (`j` `0` se `n - 1` tak `N` baar chalta hai aur `i` bhi maximum `N` baar aage badhta hai; har element `O(1)` mein add/subtract hota hai) | Space: `O(1)` (sirf constant integer variables use ho rahe hain, koi extra array ya map nahi).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` (`0` se `n - k`) se shuru karke `k` elements ka sum nested loop se nikalna aur maximum track karna (`O(N * K)`).
2. **Bottleneck:**
   Har window ke liye shuru se `k` elements dobara jodne se `O(N * K)` time lagta tha, aur pichle code mein `maxSum = 0` rakhne par all-negative arrays galat `0` dete the.
3. **Optimization:**
   `maxSum = Integer.MIN_VALUE` ke saath sliding window (`sum += arr[j]`, `len == k` par `maxSum` update aur `sum -= arr[i]`, `i++`) use karne se `O(N)` time aur `O(1)` space mein negative numbers ke saath bhi exact answer mil jaata hai.