## Smallest Positive Integer That Cannot Be Represented as Sum

- **Trigger (Pehchan):**
  Sorted/unsorted positive numbers ke array se
  kisi bhi subset ka sum banakar sabse chhota
  positive integer (`>= 1`) nikalna ho jo kisi bhi
  subset sum se nahi ban sakta -> **Sort +
  Reachable Prefix Sum Boundary (`ans`)**
  (`ans = 1` se shuru karke har element `arr[i]`
  se check karna ki `[1..ans-1]` ke baad `ans`
  ban sakta hai ya gap aa raha hai).

- **Variables:**
  - `n`: array ki kul length (`arr.length`).
  - `ans`: abhi tak ka sabse chhota positive sum
    jo nahi ban paaya (`1` se shuru; jab tak
    `arr[i] <= ans` hai, `1` se `ans - 1` tak
    ke saare sums reachable maane jaate hain).
  - `i`: `0` se `n - 1` tak sorted array ko scan
    karne wala loop index.

- **Core Logic:**
  - `Arrays.sort(arr)` se array ko ascending order
    mein jamaate hain aur `ans = 1` lete hain (kyunki
    sabse chhota missing positive sum `1` se test
    hota hai).
  - `i = 0` se `n - 1` ke loop mein agar `arr[i] > ans`
    ho, toh `ans` aur `arr[i]` ke beech gap aa jaata
    hai aur `ans` kisi bhi subset se nahi ban sakta—
    isliye turant `return ans` kar dete hain.
  - Agar `arr[i] <= ans` (`else`) ho, toh `1..ans-1`
    ke saare sums mein `arr[i]` jodne se ab `1` se
    `ans + arr[i] - 1` tak ke sabhi sums ban
    sakte hain; isliye `ans += arr[i]` karke agla
    unreached candidate set karte hain, aur loop
    khatam hone par `ans` return hota hai.

- **Edge Cases:**
  - Array ka pehla element `> 1` ho (jaise `[2, 3, 5]`)
    -> pehle hi step `i = 0` mein `2 > 1` (`ans`)
    true hoga aur `1` return ho jaayega.
  - Saare elements se `1` se total sum tak har
    number ban jaata ho -> loop `n` tak chal kar
    `totalSum + 1` (`ans`) return karega.
  - Duplicate values hon -> `arr[i] <= ans` se
    duplicate bhi reachable range ko `ans + arr[i]`
    tak badha deta hai.

- **Complexity:**
  Time: `O(N log N)` (`Arrays.sort` mein `O(N log N)`
  aur single `for` loop mein `O(N)`) | Space:
  `O(1)` auxiliary (ya sorting stack ke hisaab se
  implementation-dependent)

### The "Why" Check
1. **Brute Force:**
   Saare `2^N` subsets ka sum nikaal kar un sums
   ko store karna aur `1` se shuru karke pehla
   missing positive number dhoondhna (`O(2^N)`).
2. **Bottleneck:**
   Subsets ki sankhya exponentially (`2^N`)
   badhti hai, isliye har subset sum generate karna
   bade arrays ke liye infeasible hota hai.
3. **Optimization:**
   Sorting ke baad `ans` boundary track karne se
   har element ke liye `arr[i] <= ans` check karke
   contiguous reachable range ko `ans += arr[i]`
   se seedha extend kar lete hain (`O(N log N)`).

---