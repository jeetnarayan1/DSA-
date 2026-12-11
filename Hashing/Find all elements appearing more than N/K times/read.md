## Elements Appearing More Than `N / K` Times (HashMap Frequency + Threshold Count)

- **Trigger (Pehchan):**
  Array mein aise distinct elements ki sankhya
  ginni ho jinki frequency strictly `n / k`
  (`arr.length / k`) se zyada ho -> **Two-Pass
  HashMap Frequency + `> n / k` Threshold Check**
  (pehle loop mein har element ki count `map` mein
  store karna, doosre loop mein `map.keySet()` ke
  har element ke liye `map.get(val) > n / k` check
  karke `count++` karna).

- **Variables:**
  - `count`: aise elements ki sankhya jinki
    frequency `n / k` se badi hai (`0` se shuru).
  - `n`: input array `arr` ki kul length
    (`arr.length`).
  - `map`: `HashMap<Integer, Integer>` jo har
    distinct element `val` ki kul frequency store
    karta hai.
  - `val`: pehle loop mein `arr` ka current element
    aur doosre loop mein `map` ki distinct key.

- **Core Logic:**
  - Pehle `for (int val : arr)` loop mein
    `map.put(val, map.getOrDefault(val, 0) + 1)`
    se har element ki total frequency `map` mein
    record karte hain.
  - `int n = arr.length` aur `k` se integer
    division `n / k` hota hai; doosre `for (int val : map.keySet())`
    loop mein har distinct element ke liye check
    karte hain ki kya `map.get(val) > n / k` hai?
  - Agar `true` ho toh `count++` karte hain (kyunki
    iteration `map.keySet()` par hai, har qualifying
    element sirf ek hi baar count hota hai), aur
    aakhir mein `count` return kar dete hain.

- **Edge Cases:**
  - Frequency `n / k` ke barabar ho (strictly bada
    na ho) -> `>` condition false rahegi, isliye
    wo element count mein nahi aayega.
  - `k == 0` ho -> `n / k` par `ArithmeticException`
    (`divide by zero`) aa sakti hai; valid problem
    constraints mein `k >= 1` hota hai.
  - Koi bhi element `> n / k` baar na aaye ->
    `count` `0` return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (`N` elements ka frequency pass +
  at most `N` distinct keys ka threshold check
  with `O(1)` average `HashMap` lookup/insert) |
  Space: `O(N)` (`map` mein distinct elements ki
  frequency store karne ke liye).

### The "Why" Check
1. **Brute Force:**
   Har element `arr[i]` ke liye poore array ko
   scan karke uski frequency ginna, `> n / k`
   check karna, aur duplicate counting se bachne
   ke liye pehle dekhe gaye elements ko alag se
   track karna (`O(N^2)`).
2. **Bottleneck:**
   Har element ki count nikalne ke liye baar-baar
   array traverse karne se `O(N^2)` time lagta
   tha.
3. **Optimization:**
   `HashMap` mein frequencies ek baar store karke
   `map.keySet()` par `map.get(val) > n / k` check
   karne se `O(N)` time mein exact count mil jaata
   hai.

---