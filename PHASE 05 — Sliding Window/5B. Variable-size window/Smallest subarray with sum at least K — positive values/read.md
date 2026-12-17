## Smallest Subarray With Sum At Least K — Positive Values (Variable-Size Sliding Window — Minimum Length Variant)

- **Trigger (Pehchan):**
  Non-negative / positive values wale array (`arr`) mein aise contiguous subarray ki **minimum length** (`ans`) nikaalni ho jiska sum diye gaye target (`x`) se **kam se kam `x` (`>= x`)** ho (jaise LeetCode 209: *Minimum Size Subarray Sum*), aur koi aisa subarray na mile toh **`0`** return karna ho -> **Variable-Size Sliding Window (`i` left, `j` right) + Shrink While `sum >= x` + Track Min Length** (`sum += arr[j]` karke jab tak `sum >= x` ho tab tak `ans = Math.min(ans, j - i + 1)` se minimum window length update karna, `sum -= arr[i]` se left element hatana, aur `i++` karna).

- **Variables:**
  - `n`: input array `arr` ki length (`arr.length`).
  - `ans`: abhi tak milne wale valid (`sum >= x`) subarrays ki minimum length (`Integer.MAX_VALUE` se initialize taaki minimum ka sahi comparison ho sake; agar update na ho toh aakhir mein `0` return hota hai).
  - `sum`: current sliding window `[i .. j]` ke elements ka running sum (`0` se shuru).
  - `i`: sliding window ka left/start pointer (`0` se shuru; current window ko shrink karke aur chhota valid subarray dhoondhne ke liye `sum >= x` hone par aage badhta hai).
  - `j`: right/end pointer (`0` se `n - 1` tak loop karke window ko expand karta hai).

- **Core Logic:**
  - `ans = Integer.MAX_VALUE`, `sum = 0`, aur `i = 0` set karke `for (int j = 0; j < n; j++)` loop chalate hain.
  - Har step mein `sum += arr[j]` se naya element `arr[j]` window `[i .. j]` mein jodte hain.
  - Jab tak `sum >= x` hota hai, tab tak current window valid hai:
    - `ans = Math.min(ans, j - i + 1)` se abhi tak ki sabse chhoti valid window ki length update karte hain.
    - Kya isse bhi chhota valid subarray isi end `j` par mil sakta hai? Isliye `sum -= arr[i]` se leftmost element hatate hain aur `i++` karte hain.
  - Loop khatam hone ke baad check karte hain: agar `ans == Integer.MAX_VALUE` ho (matlab kisi bhi subarray ka sum `x` tak nahi pahuncha), toh `0` return karte hain; warna `ans` return kar dete hain.

- **Edge Cases:**
  - Kisi bhi subarray ka sum `x` se kam rahe (jaise `arr = [1, 2, 3]`, `x = 10`) -> `sum >= x` kabhi true nahi hoga, `ans` `Integer.MAX_VALUE` hi rahega, aur `0` return hoga.
  - Koi single element hi `>= x` ho (jaise `arr = [2, 10, 3]`, `x = 8`) -> `j = 1` par `sum = 12 >= 8` hoga, `ans = 1` banega, `arr[2]` hatne par `sum = 2 < 8` hokar loop rukega, aur minimum length `1` return hogi.
  - Poore array ka sum `>= x` ho par koi chhota subarray `>= x` na ho -> `i` aage badhne par `sum < x` hote hi shrinking ruk jaayegi aur `ans` exact minimum length dega.
  - Note: Array mein **negative** numbers hon toh `sum -= arr[i]` karne par `sum` ghatne ke bajay badh bhi sakta hai, isliye ye `while (sum >= x)` sliding window approach positive/non-negative arrays ke liye exact hai.

- **Time & Space Complexity:**
  Time: `O(N)` (`j` `0` se `n - 1` tak `N` baar chalta hai aur `i` bhi poore array mein maximum `N` baar aage badhta hai; har element `sum` mein once add aur at most once subtract hota hai) | Space: `O(1)` (sirf constant integer variables use ho rahe hain, koi extra array ya map nahi).

### The "Why" Check
1. **Brute Force:**
   Har starting index `i` (`0` se `n - 1`) aur ending index `j` (`i` se `n - 1`) ke liye subarray sum nikalna aur `sum >= x` milte hi `j - i + 1` ka minimum lena (`O(N^2)` running sum ya `O(N^3)` three loops).
2. **Bottleneck:**
   Har starting index ke liye aage ke saare end indices scan karne se `O(N^2)` / `O(N^3)` time lagta tha.
3. **Optimization:**
   Positive/non-negative array par variable-size sliding window (`i` aur `j`) se `j` badhaate hue `sum >= x` hote hi `ans` update aur `i++` se window shrink karne se `O(N)` time aur `O(1)` space mein minimum length subarray mil jaata hai.