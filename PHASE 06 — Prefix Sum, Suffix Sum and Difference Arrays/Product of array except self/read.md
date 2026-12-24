## Product of Array Except Self (Zero-Count + Total Non-Zero Product Division)

- **Trigger (Pehchan):**
  Array (`arr`) ke har index `i` ke liye baaki sabhi elements ka **product** (`res[i]`) nikaalna ho (jaise LeetCode 238 / *Product of Array Except Self*) -> **Zero Counter + Non-Zero Product + Division** (note: division-free Prefix/Suffix product approach zyada standard aur safe hoti hai).

- **Variables:**
  - `n`: input array `arr` ki length.
  - `zeros`: array mein `0` ki total count.
  - `indx`: agar exactly ek `0` ho, toh uska index (`-1` se initialized).
  - `prod`: sabhi **non-zero** elements ka product (`1` se initialized).
  - `res`: output `int[n]` array.

- **Core Logic:**
  - **Intuition:** Agar poore array ka product `prod` nikaal liya jaye, toh kisi bhi index `i` ka answer `prod / arr[i]` hona chahiye—lekin `0` aane par division toot jaata hai, isliye `zeros` ki count (`0`, `1`, ya `>= 2`) ke hisaab se cases baante gaye hain.
  - **Precompute:** Ek pass mein `arr` scan karke `zeros` ginte hain, single zero ka `indx` save karte hain, aur non-zero elements ko `prod` mein multiply karte hain.
  - **Build Result:**
    - `zeros == 0`: har `i` ke liye `res[i] = prod / arr[i]`.
    - `zeros == 1`: sirf `res[indx] = prod` set karke `break` (baaki sab `0` rahenge).
    - `zeros >= 2`: koi branch nahi chalti, isliye `res` ke sabhi elements `0` hi rehte hain.

- **Edge Cases:**
  - `zeros >= 2`: har index ka product `0` hoga (handeled by default `0` initialization).
  - `zeros == 1`: sirf us zero wale index par non-zero product aayega, baaki `0`.
  - Large products / `int` overflow: `prod` ya `prod / arr[i]` `int` range cross kar sakta hai; aur interview mein division-allowed hai ya nahi ye bhi check karna chahiye.

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(N)` (`res` array ke liye; `O(1)` auxiliary extra space)

### The "Why" Check
1. **Brute Force:**
   Har index `i` ke liye `j != i` par loop chala kar product nikalna (`O(N^2)`).
2. **Bottleneck:**
   Har index par baaki elements ka product dobara multiply karne se `O(N^2)` time lagta tha.
3. **Optimization:**
   Single pass mein `prod` aur `zeros` track karke `O(N)` mein answer nikaal liya (note: strictly division-free constraint ke liye Prefix Product + Suffix Product array ya running suffix variable use karein).


- If the array has no zeros, product of array at any index (excluding itself) can be calculated by dividing the total product by the current element. 
- If there is exactly one zero, the product for that index will be the product of all other non-zero elements, while the elements in rest of the indices will be zero. 
- If there are more than one zero, the product for all indices will be zero, since multiplying by zero results in zero.