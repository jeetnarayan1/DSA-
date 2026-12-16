## Maximum Sum of Distinct Subarrays With Length K (Fixed-Size Sliding Window + Frequency HashMap)

- **Trigger (Pehchan):**
  Array (`nums`) mein **exact length `k`** ke aise contiguous subarrays ka **maximum sum** nikalna ho jinke **saare `k` elements distinct (unique)** hon (jaise LeetCode 2461: *Maximum Sum of Distinct Subarrays With Length K*), aur koi aisa valid subarray na ho toh **`0`** return karna ho -> **Fixed-Size Sliding Window + Frequency `HashMap` + Distinct Count Check (`map.size() == k`)** (pehle `0` se `k - 1` tak ki window ka `currentSum` aur frequency `map` banakar `map.size() == k` hone par `maxSum` set karna; phir `i = k` se `n - 1` tak naya `nums[i]` add karke outgoing `outElem = nums[i - k]` ko `currentSum` aur `map` se hatana, aur `map.size() == k` hone par `maxSum` update karna).

- **Variables:**
  - `n`: input array `nums` ki length (`nums.length`).
  - `maxSum`: abhi tak milne wale valid (`map.size() == k`) distinct-element subarrays ka maximum sum (`0L` se initialized, isliye koi valid `k`-length distinct window na mile toh `0` return hota hai; `long` taaki large sums mein overflow na ho).
  - `currentSum`: current `k`-length window ke elements ka running `long` sum.
  - `map`: `HashMap<Integer, Integer>` jo current window ke har element ki frequency store karta hai; `map.size() == k` hone ka matlab hai ki window ke sabhi `k` elements distinct hain.
  - `i`: pehle loop mein `0` se `k - 1` tak initial window banane ke liye aur doosre loop mein `k` se `n - 1` tak naye incoming element ko point karne wala index.
  - `outElem`: window slide hone par bahar jaane wala leftmost element `nums[i - k]`.

- **Core Logic:**
  - `maxSum = 0L`, `currentSum = 0L`, aur `HashMap<Integer, Integer> map` initialize karte hain.
  - Pehle `0` se `k - 1` tak loop chala kar pehli `k`-sized window ka `currentSum` nikaalte hain aur har element ki frequency `map` mein daalte hain; agar `map.size() == k` ho toh `maxSum = currentSum` set karte hain.
  - Phir `i = k` se `n - 1` tak loop chalakar window ko har step mein `1` position right slide karte hain:
    - Naye element `nums[i]` ko `currentSum` mein jodte hain aur `map` mein uski frequency `1` badhate hain.
    - Purane element `outElem = nums[i - k]` ko `currentSum` se ghatate hain aur `map` mein uski frequency `1` kam karte hain; agar frequency `0` ho jaaye toh `map.remove(outElem)` se key hata dete hain.
    - Ab window mein phir se `k` elements hain: agar `map.size() == k` ho (saare `k` elements unique hon), toh `maxSum = Math.max(maxSum, currentSum)` se maximum sum update karte hain.
  - Loop khatam hone par `maxSum` return kar dete hain.

- **Edge Cases:**
  - Kisi bhi `k`-length window mein saare elements distinct na hon (jaise `[4, 4, 4]`, `k = 3`) -> `map.size()` kabhi `k` ke barabar nahi hoga aur `0` return hoga.
  - Large element values ya large `k` se sum `Integer.MAX_VALUE` paar kare -> `maxSum` aur `currentSum` dono `long` hone ke kaaran integer overflow se bachte hain.
  - `k == 1` ho -> har single-element window mein `map.size() == 1` hoga aur single elements ka maximum (`>= 0`) return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (first loop `k` steps + second loop `n - k` steps = total `N` window updates, aur har `HashMap` `put`, `get`, `remove`, `size` operation average `O(1)` time leta hai) | Space: `O(K)` (`map` mein ek waqt par maximum `min(N, K)` distinct keys store hoti hain; baaki variables `O(1)` hain).

### The "Why" Check
1. **Brute Force:**
   Har starting index `start` (`0` se `n - k`) se shuru karke agle `k` elements par inner loop chala kar `HashSet` se uniqueness check karna aur sum nikalna (`O(N * K)`).
2. **Bottleneck:**
   Har nayi window ke liye shuru se `k` elements dobara scan karne aur naya set banane se `O(N * K)` time lagta tha, jabki sliding window mein `k - 1` elements pehle se maujood hote hain.
3. **Optimization:**
   Fixed-size sliding window ke saath `currentSum` aur frequency `HashMap` (`map.size() == k`) maintain karne se `O(N)` time aur `O(K)` space mein maximum distinct-element `k`-subarray sum mil jaata hai.