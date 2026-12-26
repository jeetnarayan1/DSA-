## Corporate Flight Bookings (Difference Array + Prefix Sum)

- **Trigger (Pehchan):**
  `1` se `n` tak numbered flights par multiple **range bookings `[first, last, seats]`** di hon aur har flight ki final total seats chahiye -> **Difference Array + Prefix Sum** (LeetCode 1109).

- **Variables:**
  - `ans`: `int[n]` array jo pehle **difference marks** rakhta hai, aur end mein prefix sum ke baad final seat counts ban jaata hai.
  - `first`, `last`: booking ki 0-based start aur end flight indices (`seat[0] - 1`, `seat[1] - 1`).
  - `seats`: range `[first .. last]` ki har flight mein add hone wali seats (`seat[2]`).

- **Core Logic:**
  - **Step 1 — Sirf Boundaries Mark Karo (`ans[first] += seats`, `ans[last + 1] -= seats`):**
    Har booking ke liye beech ki saari flights par loop chalane ke bajay sirf start aur end ke baad ka point mark karte hain. `ans[first] += seats` se baad mein running sum `first` se aage sab mein `+seats` faila dega.
  - **Step 2 — Effect Roko (`if (last < n - 1) ans[last + 1] -= seats`):**
    Booking sirf `last` flight tak hai, isliye `last + 1` par `-seats` rakh kar prefix sum ko wahan se aage add hone se rok dete hain.
  - **Step 3 — Running Prefix Sum (`ans[i] += ans[i - 1]`):**
    End mein `1` se `n - 1` tak running sum nikaalte hi saari overlapping bookings ek saath combine ho jaati hain aur har flight ki exact total seats mil jaati hain.

- **Edge Cases:**
  - `last == n - 1` (booking aakhiri flight tak ho) -> `if (last < n - 1)` guard `ArrayIndexOutOfBoundsException` se bachata hai.
  - 1-based input (`seat[0]`, `seat[1]`) -> `- 1` karke 0-based indexing mein convert karna zaroori hai.
  - `n == 1` -> prefix sum loop nahi chalta aur single flight par direct `ans[0]` return hota hai.

- **Time & Space Complexity:**
  Time: `O(B + N)` (`B = bookings.length`) | Space: `O(1)` auxiliary extra space (`ans` output array ke alawa)

### The "Why" Check
1. **Brute Force:**
   Har booking `[first, last, seats]` ke liye `first` se `last` tak loop chala kar `ans[i] += seats` karna (`O(B * N)`).
2. **Bottleneck:**
   Badi aur overlapping bookings mein ek hi flight ko baar-baar update karne se kaam repeat hota tha.
3. **Optimization:**
   Difference array se har booking ko `O(1)` (sirf 2 writes) mein record karke ek `O(N)` prefix sum pass se saari flights ka final count nikaal liya.