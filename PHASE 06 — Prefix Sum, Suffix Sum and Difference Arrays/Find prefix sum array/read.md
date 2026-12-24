## Prefix Sum Array (Running Cumulative Sum)

- **Trigger (Pehchan):**
  Array (`arr`) ke har index `i` tak ka **cumulative (running) sum** nikaalna ho (`ans[i] = arr[0] + arr[1] + ... + arr[i]`), taaki baad mein range-sum queries fast ho sakein -> **Prefix Sum Array**.

- **Variables:**
  - `ans`: `ArrayList<Integer>` jisme har index `i` ka cumulative sum store hota hai (`ans.get(i)` = `arr[0..i]` ka sum).
  - `i`: current index (`1` se `arr.length - 1` tak).

- **Core Logic:**
  - **Intuition:** Har naye element ka prefix sum pichle prefix sum mein current element jodne se mil jaata hai—`0` se dobara add karne ki zaroorat nahi.
  - **Build:** `ans` mein pehle `arr[0]` daalte hain; phir `i = 1` se `n - 1` tak `arr[i] + ans.get(i - 1)` add karte hain.
  - **Return:** Poora cumulative sum list `ans` return kar dete hain.

- **Edge Cases:**
  - Empty array (`arr.length == 0`) -> `arr[0]` par `IndexOutOfBoundsException` aayega (pehle guard check lagana chahiye).
  - Large sums / negative numbers -> `int` overflow ho sakta hai (bade constraints ke liye `long` use karein).

- **Time & Space Complexity:**
  Time: `O(N)` | Space: `O(N)` (`ans` list ke liye)

### The "Why" Check
1. **Brute Force:** Har index `i` ke liye `0` se `i` tak loop chala kar sum nikalna (`O(N^2)`).
2. **Bottleneck:** Pichle indices ka sum baar-baar recalculate ho raha tha.
3. **Optimization:** `ans.get(i - 1)` reuse karke `O(N)` mein saare prefix sums ban gaye.