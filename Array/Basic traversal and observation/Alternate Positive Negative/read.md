## Rearrange Array Elements by Sign (Index Parity Placement)

- **Trigger (Pehchan):**
  Array mein positive aur negative elements ko **alternating positions** (`+,-,+,-...`) mein rakhna ho (relative order preserve karte hue, jaise LeetCode 2149) -> **Result Array + Two Index Pointers (`pos = 0`, `neg = 1`, step `+= 2`)**.

- **Variables:**
  - `ans`: naya `int[n]` array jisme alternating arrangement banaya jaata hai.
  - `pos`: next positive element ke liye even index (`0, 2, 4, ...`).
  - `neg`: next negative element ke liye odd index (`1, 3, 5, ...`).

- **Core Logic:**
  - **Idea:** Har element ko uske sign ke hisaab se seedha sahi parity slot (`pos` ya `neg`) mein daal do taaki baad mein swap/shift na karna pade.
  - **Placement:** Loop mein `val >= 0` ho toh `ans[pos] = val` karke `pos += 2` karte hain; warna `ans[neg] = val` karke `neg += 2` karte hain.
  - **Return:** Ek pass ke baad `ans` return kar dete hain.

- **Edge Cases:**
  - Equal positive aur negative counts na hon (ya `0` aaye) -> `pos` ya `neg` `n` cross karke `ArrayIndexOutOfBoundsException` de sakta hai (LeetCode 2149 mein equal counts guaranteed hote hain).
  - Empty array (`n == 0`) -> empty `ans` return hota hai.

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(N)` (`ans` array ke liye)

### The "Why" Check
1. **Brute Force:** Positive aur negative elements ko do alag lists/arrays mein store karke merge karna (same complexity, par extra allocation steps aur clarity kam).
2. **Bottleneck:** In-place alternating rearrangement bina extra space ke relative order maintain karne mein `O(N^2)` rotations mangta hai.
3. **Optimization:** `pos` aur `neg` pointers se single pass mein exact target index par placement karke `O(N)` time mein order preserve ho jaata hai.
