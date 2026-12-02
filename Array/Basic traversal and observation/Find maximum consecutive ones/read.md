Max Consecutive Ones

* **Trigger (Pehchan):**
  Binary/array mein continuous `1`s (ya kisi target
  element) ki sabse lambi streak/count chahiye
  -> **Running Counter + Reset on Break**.

* **Core Logic:**
  * `cnt` (current streak) aur `maxi` (best streak) ko
    `0` se start karein.
  * `nums[i] == 1` mile toh `cnt++` karein aur
    `maxi = Math.max(maxi, cnt)` update karein.
  * `0` (ya break) milte hi streak toot jayegi, isliye
    `cnt = 0` kar dein.

* **Edge Cases:**
  * Array mein koi `1` na ho (`[0, 0, 0]`) -> `0`
    return hoga.
  * Saare elements `1` hon (`[1, 1, 1]`) -> `n`
    return hoga.
  * Array empty ho (`n == 0`) -> `0` return hoga.

* **Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har index `i` se start karke aage tab tak badhein
   jab tak `1` milta rahe, aur har streak ki length
   check karein (`Time: O(N^2)`).
2. **Bottleneck:**
   Ek hi `1`s ke group ke andar aane wale elements
   ko baar-baar alag-alag start points se re-scan
   karna pad raha tha.
3. **Optimization:**
   Single pass mein `cnt` badhate aur `0` aate hi reset
   karte hue `O(N)` time aur `O(1)` space mein max
   streak nikaal li.

---
