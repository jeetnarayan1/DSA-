## 6. Rotate Array by One (Clockwise / Right)

* **Trigger (Pehchan):**
  Array ke sabhi elements ko 1 step right shift karna hai
  aur last element ko start mein lana hai
  -> **Store & Shift (Right-to-Left)**.

* **Core Logic:**
  * Last element (`arr[n-1]`) ko `temp` mein save karein.
  * Peeche se (`n-1` se `1` tak) loop chalayein aur har
    element ko ek step aage shift karein (`arr[i] = arr[i-1]`).
  * Loop ke baad `arr[0] = temp` set kar dein.

* **Edge Cases:**
  * Array empty ho (`n == 0`) -> `arr[n-1]` par error aayega,
    isliye `if (n <= 1) return;` lagana safe rehta hai.
  * Sirf 1 element ho (`n == 1`) -> loop nahi chalega,
    array waisa hi rahega.
  * Left-to-right shift karne par data overwrite ho jayega,
    isliye hamesha right-to-left shift karein.

* **Complexity:**
  Time: `O(N)` | Space: `O(1)`

---
