## Longest Non-Decreasing Subarray After At Most One Operation (Run Partitioning + Adjacent Segment Merge Check)

- **Trigger (Pehchan):**
  Array (`nums`) mein **at most one element** (ya operation) modify/change karke **longest non-decreasing contiguous subarray** (`res`) nikaalni ho -> **Contiguous Non-Decreasing Run Scan + Boundary Bridge Check (`prevSubLen`, `changeLeft`, `changeCurr`)** (har non-decreasing run `[i .. j]` ki length `len` nikaal kar `Math.min(len + 1, n)` se single-side extension check karna, aur `i >= 2` par previous run ke saath merge karke `prevSubLen + len` try karna).

- **Variables:**
  - `n`: input array `nums` ki length (`nums.length`).
  - `i`: current non-decreasing run ka start index (`0` se shuru; har run ke baad `j + 1` par jump karta hai).
  - `prevSubLen`: pichle non-decreasing run ki length (`0` se initialized).
  - `res`: abhi tak milne wale valid non-decreasing subarray ki maximum length (`1` se initialized).
  - `j`: current non-decreasing run ka end index (`while (j + 1 < n && nums[j] <= nums[j + 1])` se expand hota hai).
  - `len`: current run `[i .. j]` ki length (`j - i + 1`).
  - `changeLeft`: boolean flag (`nums[i - 2] <= nums[i]`) jo check karta hai ki kya `nums[i - 1]` ko adjust karke previous run aur current run ko joda ja sakta hai.
  - `changeCurr`: boolean flag (`(i + 1 < n) && (nums[i - 1] <= nums[i + 1])`) jo check karta hai ki kya `nums[i]` ko adjust karke previous run (`nums[i - 1]` tak) aur aage ke elements (`nums[i + 1]`) ko connect kiya ja sakta hai.

- **Core Logic:**
  - `prevSubLen = 0` aur `res = 1` se shuru karke `while (i < n)` loop chalate hain.
  - `j = i` se aage badhte hue `nums[j] <= nums[j + 1]` tak current non-decreasing segment nikaalte hain; length `len = j - i + 1` hoti hai.
  - Ek element change karke existing run ko `1` se badhane ka candidate `Math.min(len + 1, n)` se `res` mein update karte hain.
  - Agar `i >= 2` ho (matlab pichla run `nums[i - 1]` par khatam hua hai), toh do bridge conditions check karte hain:
    - `changeLeft = (nums[i - 2] <= nums[i])`: `nums[i - 1]` ko badal kar `prevSubLen + len` merge possible hai ya nahi.
    - `changeCurr = (i + 1 < n) && (nums[i - 1] <= nums[i + 1])`: `nums[i]` ko badal kar bridge banaya ja sakta hai ya nahi.
    - Kisi bhi ek ke true hone par `res = Math.max(res, prevSubLen + len)` update karte hain.
  - `prevSubLen = len` save karke `i = j + 1` par next run shuru karte hain.
  - Note: Ye heuristic boundary-bridge approach kuch cases mein strict optimality miss kar sakti hai (jaise jab `prevSubLen` ke andar `nums[i - 1]` se bada element ho ya `len == 1` ho aur `nums[i - 1] > nums[i + 1]` par `changeLeft` false ho, ya `nums[i - 2] > nums[i]` ho par `prevSubLen` ke end ko shrink karke better merge mil sake); exact `O(N)` DP/two-pass solutions (`inc`/`dec` or `noChange`/`oneChange` states) zyada strict guarantees dete hain.

- **Edge Cases:**
  - `n == 1` ho -> loop ek baar chalta hai, `len = 1`, `res = Math.max(1, Math.min(2, 1)) = 1` return hota hai.
  - Array pehle se non-decreasing ho (jaise `[1, 2, 3, 4]`) -> pehla run `len = n`, `Math.min(n + 1, n) = n` se `res = n` return hota hai.
  - Strictly decreasing array ho (jaise `[5, 4, 3, 2]`) -> har run `len = 1`, `Math.min(2, 1)` ke bajay `Math.min(2, 4) = 2` se `res = 2` return hota hai.

- **Time & Space Complexity:**
  Time: `O(N)` (`i` aur `j` poore array mein monotonically aage badhte hain; har element `j` se maximum ek baar visit hota hai) | Space: `O(1)` (sirf constant integer aur boolean variables use ho rahe hain).

### The "Why" Check
1. **Brute Force:**
   Har index `idx` aur har candidate value par array modify karke longest non-decreasing subarray nikalna (`O(N^2)` ya `O(N^3)`).
2. **Bottleneck:**
   Har possible modification ke liye poore array ko dobara scan karne se `O(N^2+)` time lagta tha, jabki non-decreasing segments ke beech sirf `1` gap hota hai.
3. **Optimization:**
   Runs ko `O(N)` mein partition karke `prevSubLen` aur local bridge checks (`changeLeft`, `changeCurr`) se `O(N)` time aur `O(1)` space mein candidate merges evaluate kiye jaate hain.


   ### 💡 Core Idea:
Array ko sorted (non-decreasing) tukdon (segments) mein todo aur check karo ki kya **1 element** badalne se do padosi tukde merge ho sakte hain.

### 🔍 Boundary Visual:
`[ ... nums[i-2], nums[i-1] ]  |  [ nums[i], nums[i+1] ... ]`
* **Pichhla segment:** Index `i-1` par khatam (kyunki `nums[i-1] > nums[i]`).
* **Current segment:** Index `i` se shuru.

### ⚙️ Step-by-Step Logic:
1. **Segment Find:** `j` ko tab tak badhao jab tak `nums[j] <= nums[j+1]`. Length `len = j - i + 1`.
2. **Single Extend:** Ek padosi element badal kar current segment ko 1 se badhao:
   `res = max(res, min(len + 1, n))`
3. **Merge Two Segments (`i >= 2`):** Boundary (`|`) todne ke 2 options:
   * **Option A (`changeLeft`):** `nums[i-1]` ko `nums[i]` banao → Valid agar `nums[i-2] <= nums[i]`.
   * **Option B (`changeCurr`):** `nums[i]` ko `nums[i-1]` banao → Valid agar `i + 1 < n && nums[i-1] <= nums[i+1]`.
   * Agar koi ek bhi true ho: `res = max(res, prevSubLen + len)`.
4. **Update:** `prevSubLen = len`, `i = j + 1`.

### ⏱️ Complexity:
* **Time:** `O(N)` (har element max 2 baar visit hota hai)
* **Space:** `O(1)`
