## Symmetric Pairs in an Array (Single-Pass HashMap Reverse-Pair Lookup)

- **Trigger (Pehchan):**
  2D array mein `(a, b)` pairs diye hon aur aise
  symmetric pairs dhoondhne hon jahan `(a, b)`
  aur `(b, a)` dono array mein maujood hon ->
  **Single-Pass HashMap Reverse-Pair Lookup**
  (`(first, second)` ke liye `hash` mein `second -> first`
  ka match check karna; match mile toh `{second, first}`
  result mein add karna, warna `hash.put(first, second)`
  store karna).

- **Variables:**
  - `n`: input 2D array `arr` mein pairs ki kul
    sankhya (`arr.length`).
  - `result`: `List<int[]>` jo milne wale symmetric
    pairs ko store karti hai.
  - `hash`: `HashMap<Integer, Integer>` jo pehle
    dekhe gaye `(first -> second)` mappings ko
    store karta hai taaki reverse pair `O(1)` mein
    check ho sake.
  - `i`: `0` se `n - 1` tak pairs traverse karne
    wala loop index.
  - `first`, `second`: current pair `arr[i][0]`
    aur `arr[i][1]`.

- **Core Logic:**
  - `i = 0` se `n - 1` tak loop chala kar `first = arr[i][0]`
    aur `second = arr[i][1]` nikaalte hain.
  - Check karte hain ki kya `hash` mein key `second`
    hai aur uski mapped value `hash.get(second) == first`
    hai (matlab pehle `(second, first)` pair aa
    chuka hai):
    - Agar haan, toh `result.add(new int[]{second, first})`
      se pair add karte hain (note: `hash.get(second) == first`
      mein boxed `Integer` autounboxing hota hai;
      badi values ke liye `Objects.equals(hash.get(second), first)`
      zyada safe rehta hai).
    - Agar nahi, toh `hash.put(first, second)` se
      current pair ko aage aane wale reverse pair
      ke liye store kar dete hain.
  - Loop khatam hone par `result.toArray(new int[result.size()][])`
    se 2D array return karte hain.

- **Edge Cases:**
  - Koi symmetric pair na ho -> `result` khali
    rahega aur empty `int[0][]` array return hoga.
  - Duplicate pairs hon (jaise `(1, 2)` do baar
    aa jaaye) -> pehli baar `hash.put(1, 2)` hoga,
    dusri baar `hash.get(2)` `null` ya mismatch
    hone se false symmetric match nahi banega.
  - Self-pair `(x, x)` ho -> pehle `(x, x)` `hash`
    mein `x -> x` store hoga; dusri baar `(x, x)`
    aane par `hash.get(x) == x` match karega.

- **Time & Space Complexity:**
  Time: `O(N)` (single pass over `N` pairs + `O(1)`
  average `HashMap` lookup/insert) | Space: `O(N)`
  (`hash` map aur `result` list ke liye).

### The "Why" Check
1. **Brute Force:**
   Har pair `i` (`0` se `n - 1`) ke liye doosre
   pairs `j > i` par nested loop chala kar
   `arr[i][0] == arr[j][1] && arr[i][1] == arr[j][0]`
   check karna (`O(N^2)`).
2. **Bottleneck:**
   Har pair ka reverse dhoondhne ke liye baaki
   array scan karne se `O(N^2)` time lagta tha.
3. **Optimization:**
   Pehle dekhe gaye pairs ko `first -> second` ke
   roop mein `hash` mein rakh kar `second` key
   se `O(1)` reverse lookup karne se single `O(N)`
   pass mein symmetric pairs mil jaate hain.

---
