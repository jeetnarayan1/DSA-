## Count Distinct Elements in Every Window of Size K (Fixed-Size Sliding Window + Frequency HashMap)

- **Trigger (Pehchan):**
  Array (`arr`) ke har contiguous subarray of
  size `k` mein **distinct (unique) elements ki
  count** nikaalni ho -> **Fixed-Size Sliding
  Window + Frequency `HashMap`** (pehle `0` se
  `k - 1` tak ki window ki frequency `map` mein
  bharkar `map.size()` add karna; phir `i = k`
  se `n - 1` tak naya `arr[i]` add karke purana
  `arr[i - k]` decrement karna, frequency `0`
  hone par `map.remove(arr[i - k])` karna, aur
  har step mein `map.size()` add karna).

- **Variables:**
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `ans`: `ArrayList<Integer>` jisme har
    `k`-sized window ke distinct elements ki
    ginti (`map.size()`) store hoti hai.
  - `map`: `HashMap<Integer, Integer>` jo current
    window `[i - k + 1 .. i]` ke har element ki
    frequency store karta hai (`map.size()` se
    distinct elements ki exact count milti hai).
  - `i`: pehle loop mein `0` se `k - 1` tak
    initial window banane ke liye aur doosre loop
    mein `k` se `n - 1` tak naye incoming element
    ko point karne wala index.
  - `arr[i - k]`: window slide hone par bahar
    jaane wala leftmost element jiski frequency
    `1` se ghatayi jaati hai.

- **Core Logic:**
  - Pehle `0` se `k - 1` tak loop chala kar
    pehli window ke elements ki frequency `map`
    mein daalte hain (`map.getOrDefault(arr[i], 0) + 1`),
    aur `ans.add(map.size())` se pehli window ke
    distinct elements ki count save karte hain.
  - Phir `i = k` se `n - 1` tak loop chalakar
    window ko har step mein `1` position right
    slide karte hain:
    - Naye element `arr[i]` ki frequency `map`
      mein `1` badhate hain.
    - Outgoing element `arr[i - k]` ki frequency
      `map` mein `1` ghatate hain; agar uski
      frequency `0` ho jaaye toh `map.remove(arr[i - k])`
      se key hata dete hain taaki `map.size()`
      sirf active distinct elements gin sake.
    - Current window ke distinct count ke liye
      `ans.add(map.size())` karte hain.
  - Sabhi windows process karne ke baad `ans`
    return kar dete hain.

- **Edge Cases:**
  - Kisi element ke multiple copies window mein
    hon -> `map` uski frequency track rakhta hai,
    aur jab tak uski count `> 0` rehti hai tab
    tak wo `map.size()` mein ek hi distinct
    element gina jaata hai.
  - Saare elements same hon (jaise `[4, 4, 4, 4]`,
    `k = 2`) -> har window mein `map.size()`
    `1` rahega aur `[1, 1, 1]` return hoga.
  - `k == 1` ho -> har window mein sirf `1`
    element hota hai, isliye har step mein
    `map.size() == 1` aata hai (`n` ones ki list).
  - `k == n` ho -> pehla loop poore array ka
    `map` banata hai, doosra loop nahi chalta,
    aur `[map.size()]` return hota hai.

- **Time & Space Complexity:**
  Time: `O(N)` (first loop `k` steps + second
  loop `n - k` steps = total `N` window shifts;
  har `HashMap` `put`, `get`, aur `remove`
  operation average `O(1)` time leta hai) |
  Space: `O(K)` auxiliary space (`map` mein ek
  waqt par maximum `min(N, K)` distinct keys
  store hoti hain; output `ans` mein `n - k + 1`
  integers aate hain).

### The "Why" Check
1. **Brute Force:**
   Har starting index `start` (`0` se `n - k`)
   se shuru karke agle `k` elements par inner
   loop chala kar ek naye `HashSet` mein elements
   daalna aur `set.size()` nikalna (`O(N * K)`).
2. **Bottleneck:**
   Har nayi window ke liye shuru se `k` elements
   ko dobara `HashSet` mein insert karne se
   `O(N * K)` time lagta tha, jabki `k - 1`
   elements pehle se window mein maujood the.
3. **Optimization:**
   Frequency `HashMap` ke saath sliding window
   mein `arr[i]` add aur `arr[i - k]` decrement/remove
   karne se `O(N)` time aur `O(K)` space mein
   har window ke distinct elements mil jaate
   hain.