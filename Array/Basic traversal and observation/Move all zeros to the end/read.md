## Move All Zeros to End (Extra `ArrayList` + Two-Phase Copy Approach)

- **Trigger (Pehchan):**
  Array ke saare `0`s ko end mein shift karna ho
  aur non-zero elements ka relative order
  (`order` preserve) barabar rakhna ho ->
  **Collect Non-Zeros + Pad Remaining `0`s + Copy
  Back** (pehle `ArrayList` mein saare `arr[i] != 0`
  elements daalna, baaki bachi jagah `0` bharna,
  aur waapas `arr` mein copy kar dena).

- **Variables:**
  - `ans`: `ArrayList<Integer>` jo pehle non-zero
    elements aur phir trailing `0`s ko temporary
    store karta hai.
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `i`: array traverse karne aur `ans` se `arr`
    mein values waapas bharne wala loop index.

- **Core Logic:**
  - Pehle `for (int i = 0; i < n; i++)` loop mein
    jo bhi `arr[i] != 0` hai, use `ans.add(arr[i])`
    se list mein add karte hain—isse non-zero
    elements apna original order banaye rakhte
    hain.
  - Agle loop mein `ans.size() + 1` se `n` tak
    `ans.add(0)` karke utne hi `0`s add kiye
    jaate hain jitne elements kam hain (`n - nonZeroCount`
    zeros).
  - Aakhir mein `0` se `n - 1` tak `arr[i] = ans.get(i)`
    se modified elements ko original array `arr`
    mein copy kar dete hain.

- **Edge Cases:**
  - Saare elements `0` hon -> `ans` mein `n` zeros
    add honge aur `arr` poora `0`s se bhar jaayega.
  - Ek bhi `0` na ho -> `ans` mein saare `n`
    non-zero elements aayenge, doosra loop nahi
    chalega, aur array wahi rahega.
  - Empty array (`n == 0`) -> koi loop nahi
    chalega aur safely return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (`3` linear passes over `N`
  elements, `ArrayList` add/get `O(1)` amortized)
  | Space: `O(N)` (`ans` `ArrayList` mein `N`
  elements store karne ke liye extra memory
  lagti hai; in-place two-pointer approach se
  ise `O(1)` space mein kiya ja sakta hai).

### The "Why" Check
1. **Brute Force / Naive Shift:**
   Jab bhi `0` mile, baaki elements ko ek-ek
   step left shift karke end mein `0` rakhna
   (`O(N^2)` worst case).
2. **Bottleneck:**
   Repeated shifting mein `O(N^2)` time lagta
   tha, jabki is `ArrayList` approach mein time
   toh `O(N)` ho jaata hai par `O(N)` extra space
   lagti hai.
3. **Optimization:**
   Non-zero elements ko ek saath collect karke
   baaki jagah `0`s fill karne se `O(N)` time
   mein kaam ho jaata hai (aur follow-up mein
   `writeIdx` pointer se `O(1)` in-place space
   bhi achieve ki ja sakti hai).
