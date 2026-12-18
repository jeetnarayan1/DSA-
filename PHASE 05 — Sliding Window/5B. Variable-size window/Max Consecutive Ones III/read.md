## Max Consecutive Ones III — Longest Subarray With At Most K Zeros (Variable-Size Sliding Window)

- **Trigger (Pehchan):**
  Binary/integer array (`arr`) mein **at most `k` zeros** ko flip/include karke **maximum consecutive ones** (longest subarray length `maxLen`) nikaalni ho -> **Variable-Size Sliding Window (`l`, `r`) + Zero Counter (`allowedZero`)** (`arr[r] == 0` par `allowedZero++`; jab `allowedZero > k` ho tab `arr[l] == 0` par `allowedZero--` aur `l++` se window shrink karna; jab `allowedZero <= k` ho tab `maxLen = Math.max(maxLen, r - l + 1)` update karna).

- **Variables:**
  - `n`: input array `arr` ki length (`arr.length`).
  - `l`: sliding window ka left/start pointer (`0` se shuru; window ke andar zeros ki count `k` se zyada hone par aage badhta hai).
  - `r`: sliding window ka right/end pointer (`0` se `n - 1` tak window expand karne ke liye aage badhta hai).
  - `maxLen`: abhi tak milne wale valid (`allowedZero <= k`) subarray ki maximum length (`0` se shuru).
  - `allowedZero`: current window `[l .. r]` mein maujood zeros ki count (`0` se shuru; dhyaan rahe: naam `allowedZero` hai, par ye actual zero count track karta hai).

- **Core Logic:**
  - `l = 0, r = 0, maxLen = 0, allowedZero = 0` se shuru karke `while (r < n)` loop chalate hain.
  - Har step mein agar `arr[r] == 0` ho toh `allowedZero++` karte hain.
  - Agar `allowedZero > k` ho, toh left boundary se ek element nikaalte hain: agar `arr[l] == 0` ho toh `allowedZero--`, aur `l++` badhate hain (note: agar `arr` mein `0` aur `1` ke alawa koi value na ho toh single-step `if` aksar kaam kar jaata hai, par general/safe shrinking ke liye `while (allowedZero > k)` zyada reliable rehta hai).
  - Agar `allowedZero <= k` ho, toh `maxLen = Math.max(maxLen, r - l + 1)` se maximum length update karte hain, aur `r++` badhate hain.
  - Loop khatam hone par `maxLen` return kar dete hain.

- **Edge Cases:**
  - `k == 0` ho -> kisi bhi `0` ke aate hi `allowedZero > 0` hoga aur sirf consecutive `1`s ki maximum length return hogi.
  - `k >=` array mein total zeros ki count -> `allowedZero > k` kabhi true nahi hoga aur `maxLen = n` return hoga.
  - Array mein saare `0`s hon -> `maxLen = Math.min(n, k)` aayega (agar `k` se shrink ho raha ho toh `k` tak limit rahega).

- **Time & Space Complexity:**
  Time: `O(N)` (`r` `0` se `n - 1` tak `N` baar chalta hai aur `l` bhi maximum `N` baar aage badhta hai; har element `O(1)` mein process hota hai) | Space: `O(1)` (sirf constant integer variables use ho rahe hain, koi extra array ya map nahi).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` (`0` se `n - 1`) aur ending index `j` (`i` se `n - 1`) ke liye subarray mein zeros ginna aur `zeros <= k` hone par `j - i + 1` ka maximum lena (`O(N^2)` / `O(N^3)`).
2. **Bottleneck:**
   Har subarray ke zeros ko dobara count karne se `O(N^2)` / `O(N^3)` time lagta tha.
3. **Optimization:**
   Variable-size sliding window (`l`, `r`) ke saath `allowedZero` counter rakhne se `O(N)` time aur `O(1)` space mein longest subarray with at most `k` zeros mil jaata hai.