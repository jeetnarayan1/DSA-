## First Repeating Element (1-Based Earliest Occurrence via HashMap)

- **Trigger (Pehchan):**
  Array mein repeat hone wale elements mein se
  us element ki **1-based index** nikalni ho
  jiski **pehli occurrence** sabse pehle aayi
  ho (agar koi repeat na ho toh `-1`) ->
  **HashMap First-Seen Index + Min Tracking**
  (`map` mein har element ki pehli `1`-based
  position `i + 1` store karna aur repeat milne
  par `map.get(arr[i])` ka minimum `first` mein
  lena).

- **Variables:**
  - `map`: `HashMap<Integer, Integer>` jo har
    distinct `arr[i]` ki pehli `1`-based index
    (`i + 1`) store karta hai.
  - `n`: array ki kul length (`arr.length`).
  - `first`: abhi tak mile repeating elements ki
    sabse chhoti `1`-based first occurrence
    (`Integer.MAX_VALUE` se initialize).
  - `i`: `0` se `n - 1` tak array ko scan karne
    wala loop index.

- **Core Logic:**
  - `i = 0` se `n - 1` tak loop chalate hain:
    - Agar `!map.isEmpty() && map.containsKey(arr[i])`
      true ho (matalab `arr[i]` pehle bhi aa chuka
      hai), toh `first = Math.min(first, map.get(arr[i]))`
      se uski pehli occurrence (`1`-based) ki
      sabse chhoti position update karte hain.
    - Warna (`else`), `map.put(arr[i], i + 1)` se
      `arr[i]` ki pehli occurrence ka `1`-based
      index store kar lete hain (baad ke repeats
      par `map.put` nahi hota, isliye pehli
      position safe rehti hai).
  - Loop ke baad `first != Integer.MAX_VALUE` ho
    toh `first` return karte hain, warna `-1`.

- **Edge Cases:**
  - Koi bhi element repeat na ho -> `map.containsKey(arr[i])`
    kabhi true nahi hoga, `first` `Integer.MAX_VALUE`
    hi rahega, aur `-1` return hoga.
  - Ek element doosre se baad mein repeat ho,
    lekin uski pehli occurrence pehle thi (jaise
    `[1, 5, 3, 4, 3, 5, 6]`) -> `5` baad mein
    repeat hua par `5` ki pehli position `2` (`i=1`)
    hai aur `3` ki `3` (`i=2`), isliye `Math.min`
    se `2` return hoga.
  - Empty array (`n == 0`) -> loop nahi chalega aur
    `-1` return hoga.

- **Complexity:**
  Time: `O(N)` (`O(1)` average `HashMap` lookup/
  insert ke saath single pass) | Space: `O(N)`
  (`HashMap` mein distinct elements store karne
  ke liye)

### The "Why" Check
1. **Brute Force:**
   Har index `i` ke liye aage ke `j > i` par loop
   chala kar duplicate dhundhna aur sabse
   chhote `i` (`i + 1`) wale repeating element
   ki position nikalna (`O(N^2)`).
2. **Bottleneck:**
   Har element ke baaki elements ko scan karne
   se `O(N^2)` time lagta tha, aur baad mein
   aane wale repeats bhi pehle wale candidates
   ko overshadow kar sakte the.
3. **Optimization:**
   `HashMap` mein sirf pehli `1`-based position
   rakh kar `Math.min(first, map.get(arr[i]))`
   se track karne par single `O(N)` pass mein
   earliest-occurring repeating element ki index
   mil jaati hai.

---