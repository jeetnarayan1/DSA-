## 10. Remove Duplicates from Sorted Array

* **Trigger (Pehchan):**
  Sorted array se duplicates hatane hain (duplicates hamesha
  aas-paas honge) -> **Adjacent Comparison / Two Pointers**.

* **Core Logic:**
  * Pehle element (`arr[0]`) ko `ans` list mein add karein.
  * `j = 1` se end tak loop chalayein: agar `arr[j] != arr[j-1]`
    ho, toh `arr[j]` ko `ans` mein add kar dein.
  *(In-place `ans` ki jagah ek `i = 0`
  pointer rakhein aur unique milne par `arr[++i] = arr[j]`.)*

* **Edge Cases:**
  * Array empty ho (`n == 0`) -> `arr[0]` par error aayega,
    isliye `if (n == 0) return ans;` safe rehta hai.
  * Sirf 1 element ho (`n == 1`) -> loop nahi chalega, wahi
    element return hoga.
  * Saare elements same hon (`[2, 2, 2]`) -> sirf `[2]` aayega.
  * Koi duplicate na ho -> saare elements return honge.

* **Complexity:**
  Time: `O(N)` | Space: `O(1)` auxiliary (`O(N)` output list)

### The "Why" Check
1. **Brute Force:**
   Saare elements ko `LinkedHashSet` / `TreeSet` mein daal
   kar unique elements nikaalna (`Space: O(N)` extra).
2. **Bottleneck:**
   Array pehle se sorted hone ka fayda nahi uthaya, aur Set
   maintain karne ka extra memory/hashing overhead lag raha tha.
3. **Optimization:**
   Sorted array mein duplicates hamesha adjacent hote hain,
   isliye sirf `arr[j] != arr[j-1]` check karke bina kisi
   Set ke `O(N)` mein kaam ho gaya.

---
