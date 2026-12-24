## Find Pivot Index / Equilibrium Index (Running Prefix vs. Suffix Sum)

- **Trigger (Pehchan):**
  Array (`arr`) mein aisa **pivot index `i`** dhoondhna ho jiske left elements ka sum aur right elements ka sum **equal** ho (LeetCode 724 / Equilibrium Index), warna `-1` return karna ho -> **Total Sum + Running `prefSum` + `sufSum = total - prefSum - arr[i]`**.

- **Variables:**
  - `n`: array `arr` ki length.
  - `total`: poore array ka sum (`O(N)` mein pehle compute).
  - `prefSum`: index `i` ke left side ke elements ka cumulative sum (`0` se start).
  - `sufSum`: index `i` ke right side ke elements ka sum (`total - prefSum - arr[i]`).

- **Core Logic:**
  - **Intuition:** Ek baar `total` nikaal liya toh har index `i` par right sum dobara loop karke ginne ki zaroorat nahi—`sufSum` seedha `total - prefSum - arr[i]` se mil jaata hai.
  - **Check & Update:** `i = 0` se `n - 1` tak `sufSum` nikaalte hain; agar `prefSum == sufSum` ho toh turant `i` return karte hain, warna `prefSum += arr[i]` karke agle index par jaate hain.
  - **Return:** Koi pivot na mile toh `-1` return karte hain.

- **Edge Cases:**
  - Pivot at index `0` ya `n - 1` -> `prefSum == 0` ya `sufSum == 0` naturally handle ho jaata hai.
  - Negative numbers / zeros -> sum subtraction still works (`prefSum == sufSum` check valid).
  - Large sums -> `int` overflow ho sakta hai; bade constraints ke liye `long` use karein.

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har index `i` ke liye `0..i-1` aur `i+1..n-1` ka sum alag loop se nikalna (`O(N^2)`).
2. **Bottleneck:**
   Har index par left aur right sums dobara compute ho rahe the.
3. **Optimization:**
   `total` precompute karke `sufSum` ko `O(1)` subtraction se nikaal liya, jisse time `O(N)` aur space `O(1)` ho gaya.