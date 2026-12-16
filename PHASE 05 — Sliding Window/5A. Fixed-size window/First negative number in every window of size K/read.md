## First Negative Integer in Every Window of Size K (Fixed-Size Sliding Window with Lazy Pointer)

- **Trigger (Pehchan):**
  Array (`arr`) ke har contiguous subarray of
  size `k` mein **pehla negative number (`< 0`)**
  dhoondhna ho, aur agar kisi window mein koi
  negative element na ho toh **`0`** add karna
  ho -> **Fixed-Size Sliding Window + Lazy
  `firstIndx` Pointer** (`i` window end `k - 1`
  se `n - 1` tak chalaate hue `firstIndx` ko
  current window `[i - k + 1 .. i]` mein laana
  aur non-negative elements skip karna; valid
  negative mile toh `arr[firstIndx]` warna `0`
  add karna).

- **Variables:**
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `ans`: `List<Integer>` jisme har `k`-sized
    window ka first negative element (ya `0`)
    store hota hai.
  - `firstIndx`: `0` se aage badhne wala pointer
    jo current window `[i - k + 1 .. i]` ke
    andar pehle negative element ki index track
    karta hai.
  - `i`: window ka right/end index (`k - 1` se
    `n - 1` tak chalta hai, jisse current window
    `i - k + 1` se `i` tak banti hai).

- **Core Logic:**
  - `firstIndx = 0` initialize karte hain aur
    `i = k - 1` se `n - 1` tak loop chalate hain
    (kyunki pehli complete `k`-length window `i = k - 1`
    par khatam hoti hai).
  - Har `i` ke liye `while (firstIndx < i && ((firstIndx <= i - k) || arr[firstIndx] >= 0))`
    se `firstIndx` ko aage badhate hain:
    - Agar `firstIndx <= i - k` ho, toh wo index
      current window `[i - k + 1 .. i]` se bahar
      ho chuka hai, isliye aage badhate hain.
    - Agar `arr[firstIndx] >= 0` ho, toh wo
      element negative nahi hai, isliye use bhi
      skip karte hain.
  - `while` loop rukne ke baad check karte hain:
    - Agar `firstIndx < n && arr[firstIndx] < 0`
      ho, toh current window mein pehla negative
      element mil gaya—`ans.add(arr[firstIndx])`
      karte hain.
    - Warna (`firstIndx` ya toh `i` par aakar
      bhi negative nahi mila ya window mein
      negative hai hi nahi), `ans.add(0)` karte
      hain.
  - Sabhi windows process karne ke baad `ans`
    return kar dete hain.

- **Edge Cases:**
  - Kisi window mein koi negative number na ho
    (jaise `[12, -1, -7, 8, -15, 30, 16, 28]`,
    `k = 3` mein `[8, 30, 16]`) -> `firstIndx`
    `i` tak pahunch jaayega, `arr[firstIndx] < 0`
    false hoga, aur `0` add hoga.
  - Ek hi negative element multiple consecutive
    windows mein aata rahe -> jab tak `firstIndx`
    current window (`> i - k`) ke andar hai aur
    `firstIndx < i` ya `arr[firstIndx] < 0` hai,
    wahi index reuse hota rehta hai (`O(1)` amortized).
  - Array size `n < k` ho -> `for (int i = k - 1; i < n; i++)`
    nahi chalega aur empty list `[]` return hogi.

- **Time & Space Complexity:**
  Time: `O(N)` (`i` `k - 1` se `n - 1` tak
  chalta hai aur `firstIndx` poore array mein
  monotonically `0` se `n` tak sirf ek hi baar
  aage badhta hai; har element `firstIndx` dwara
  at most once cross hota hai) | Space: `O(1)`
  auxiliary space excluding output list `ans`
  (queue/deque ke bina `O(1)` extra space mein
  solve hota hai).

### The "Why" Check
1. **Brute Force:**
   Har window starting index `start` (`0` se
   `n - k`) ke liye inner loop se `start` se
   `start + k - 1` tak scan karke pehla negative
   element dhoondhna (`O(N * K)`).
2. **Bottleneck:**
   Har window ke liye shuru se negative element
   dhoondhne se `O(N * K)` time lagta tha, jabki
   standard queue/deque approach mein `O(K)` tak
   indices store karne ki extra space lagti thi.
3. **Optimization:**
   Monotonic `firstIndx` pointer se out-of-window
   (`<= i - k`) aur non-negative (`>= 0`)
   indices ko skip karne se `O(N)` time aur
   `O(1)` auxiliary space mein har window ka
   first negative element mil jaata hai.