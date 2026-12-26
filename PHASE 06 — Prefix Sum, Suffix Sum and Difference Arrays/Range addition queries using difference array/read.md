## Range Add Updates on Array (In-Place Difference Array)

- **Trigger (Pehchan):**
  Ek array `arr` par multiple **range update queries `[l, r, v]`** diye hon (har index `l` se `r` tak `v` add karna hai) aur end mein final updated array chahiye -> **Difference Array + Prefix Sum**.

- **Variables:**
  - `n`: input array `arr` ki length.
  - `l`, `r`, `v`: har query ke start index, end index, aur add ki jaane wali value (`opr` se).
  - `ans`: final updated array ko return karne ke liye `ArrayList<Integer>`.

- **Core Logic:**
  - **Step 1 — In-place Difference Array (`arr[i] -= arr[i - 1]`):**
    Array ko peeche se (`n - 1` se `1`) subtract karke difference array mein badalte hain. Peeche se isliye chalte hain taaki `arr[i - 1]` apni **original** value rakhe; aage se chalte toh `arr[i - 1]` pehle hi change ho chuka hota.
  - **Step 2 — Mark Only Boundaries (`arr[l] += v`, `arr[r + 1] -= v`):**
    Poore `[l..r]` mein loop lagane ke bajay sirf do points mark karte hain. `arr[l] += v` se baad mein prefix sum `l` se aage sab mein `+v` faila dega, aur `arr[r + 1] -= v` us effect ko `r + 1` par rok dega.
  - **Step 3 — Rebuild Array (`arr[i] += arr[i - 1]`):**
    Aage se (`1` se `n - 1`) running prefix sum nikaalne par original values wapas aa jaati hain aur saare range updates ek hi pass mein apply ho jaate hain.

- **Edge Cases:**
  - `r == n - 1` (update last index tak ho): `if (r + 1 < n)` guard `ArrayIndexOutOfBoundsException` se bachata hai.
  - `n == 0` ya `n == 1`: dono difference/prefix loops skip ho jaate hain aur single element par direct query apply ho jaati hai.
  - Input array mutation: ye approach `arr` ko **in-place** modify karti hai; agar original `arr` bachana ho toh alag copy ya extra `diff[n]` array banayein.

- **Time & Space Complexity:**
  Time: `O(N + Q)` (`Q = opr.length`) | Space: `O(1)` auxiliary extra space (`ans` output list ke alawa)

### The "Why" Check
1. **Brute Force:**
   Har query `[l, r, v]` ke liye `l` se `r` tak loop chala kar `arr[i] += v` karna (`O(Q * N)`).
2. **Bottleneck:**
   Badi ya overlapping ranges mein ek hi element ko baar-baar update karne se time waste hota tha.
3. **Optimization:**
   Difference array se har range update ko `O(1)` (sirf 2 boundary writes) mein badal diya, aur end mein ek `O(N)` prefix sum pass se poora final array bana liya.

 #  Suppose arr = [10, 20, 30] and we want to add 5 from index 0 to 1:
- Initial: [10, 20, 30]
- After 1st loop (Difference Array): [10, 10, 10] (since 20-10=10 and 30-20=10)
- After 2nd loop (+5 on [0, 1]): [15, 10, 5] (arr[0] += 5 and arr[2] -= 5)
- After 3rd loop (Prefix Sum): [15, 25, 30] (final updated array)
- The third loop takes a prefix sum (arr[i] += arr[i - 1]), which reverses the first loop and restores the updated values.