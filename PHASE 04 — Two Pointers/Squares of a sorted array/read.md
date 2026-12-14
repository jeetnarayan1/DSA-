## Squares of a Sorted Array (Two Pointers Filling from Right to Left)

- **Trigger (Pehchan):**
  Sorted array (`nums`) mein negative aur positive
  dono numbers ho sakte hain, aur unke squares
  ka sorted array (`non-decreasing` order)
  banana ho -> **Two Pointers (`i` start se,
  `j` end se) + Reverse Fill (`index = n - 1`
  se `0` tak)** (kyunki negative numbers ke
  squares bhi bade ho sakte hain, sabse bada
  square hamesha `nums[i]` ya `nums[j]` mein
  se kisi ek ka hoga; use `ans` mein peeche se
  bharte jaana).

- **Variables:**
  - `n`: input array `nums` ki length
    (`nums.length`).
  - `ans`: output array of size `n` jisme
    sorted squares peeche (`n - 1`) se aage (`0`)
    ki taraf bhare jaate hain.
  - `i`: left pointer (`0` se start hota hai,
    negative/chhote elements ki taraf badhta
    hai).
  - `j`: right pointer (`n - 1` se start hota
    hai, positive/bade elements ki taraf ghatta
    hai).
  - `index`: `ans` array mein current write
    position (`n - 1` se `0` tak ghatta hai).

- **Core Logic:**
  - Sorted array mein sabse bada square ya toh
    sabse left element (`nums[i]`) ka hoga ya
    sabse right element (`nums[j]`) ka.
  - `index = n - 1` se `0` tak loop chala kar
    `ans` ko sabse bade square se bharna shuru
    karte hain:
    - Agar `Math.abs(nums[i]) > nums[j]` ho
      (note: yahan `nums[j]` ke non-negative
      maane jaane par `Math.abs` ke saath compare
      kiya gaya hai; agar negative `nums[j]`
      bhi ho toh `Math.abs(nums[j])` zyada safe
      hota hai), toh `ans[index] = nums[i] * nums[i]`
      aur `i++` karte hain.
    - Warna `ans[index] = nums[j] * nums[j]`
      aur `j--` karte hain.
  - Poora array bharne ke baad `ans` return kar
    dete hain.

- **Edge Cases:**
  - Saare numbers negative hon (jaise `[-5, -3, -1]`)
    -> har step par `Math.abs(nums[i])` bada
    hoga, `i++` chalta rahega, aur `[1, 9, 25]`
    sorted order mein aayega.
  - Saare numbers non-negative hon (jaise `[0, 2, 4]`)
    -> har step par `nums[j]` bada hoga, `j--`
    chalta rahega, aur `[0, 4, 16]` aayega.
  - Array mein `0` ya duplicates hon (jaise `[-2, 0, 2]`)
    -> `ans` mein `[0, 4, 4]` sahi sorted order
    mein banega.

- **Time & Space Complexity:**
  Time: `O(N)` (single loop `n` steps chalta
  hai aur har step mein `O(1)` kaam hota hai)
  | Space: `O(N)` (`ans` output array of size
  `n` ke liye; in-place modification possible
  nahi kyunki `ans` naya array return karna hai).

### The "Why" Check
1. **Brute Force:**
   Har element ka square karke poore array ko
   sort (`Arrays.sort`) karna (`O(N log N)`).
2. **Bottleneck:**
   Sorting karne se `O(N log N)` time lagta
   tha, jabki input array pehle se hi sorted
   tha.
3. **Optimization:**
   Left (`i`) aur right (`j`) ends se bade
   magnitude wale element ka square nikaal kar
   `ans` ke end (`n - 1` se `0`) mein bharte
   jaane se `O(N)` time mein sorted squares
   mil jaate hain.