## Zero-Sum Triplets — Collect Index Triplets (Fix `i` + HashMap Earliest Index)

- **Trigger (Pehchan):**
  Array (`arr`) mein aise sabhi index triplets `[i, j, k]` (`i < indx < j`) nikaalne hon jahan `arr[i] + arr[indx] + arr[j] == 0` -> **Fix First Index `i` + HashMap (`value -> earliest index`)** (har `i` ke liye naya `map` banakar `j = i + 1` se scan karna, `target = -(arr[i] + arr[j])` dhoondhna, milne par `map.get(target)` se `indx` lekar `[i, indx, j]` add karna, aur `map.putIfAbsent(arr[j], j)` se `arr[j]` ka pehla index store karna).

- **Variables:**
  - `ans`: `List<List<Integer>>` jisme saare matched index triplets `[i, indx, j]` store hote hain.
  - `n`: input array `arr` ki length (`arr.length`).
  - `i`: outer loop index (`0` se `n - 1`) jo pehle element `arr[i]` ka index fix karta hai.
  - `map`: `HashMap<Integer, Integer>` jo current `i` ke liye abhi tak dekhe gaye `arr[j]` elements aur unke earliest indices ko store karta hai.
  - `j`: inner loop index (`i + 1` se `n - 1`) jo current third/right element `arr[j]` ko point karta hai.
  - `target`: required value `-(arr[i] + arr[j])` taaki `arr[i] + target + arr[j] == 0` ho.
  - `indx`: `map.get(target)` se mila wo index (`i < indx < j`) jahan `target` value pehle aayi thi.
  - `temp`: `new ArrayList<>(List.of(i, indx, j))` jo matched indices ki mutable list banakar `ans` mein add hoti hai.

- **Core Logic:**
  - Outer loop mein `i` ko `0` se `n - 1` tak chala kar `arr[i]` ko fix karte hain aur har `i` ke liye ek fresh `HashMap<Integer, Integer> map` banate hain.
  - Inner loop (`j = i + 1` se `n - 1`) mein `target = -(arr[i] + arr[j])` nikaalte hain.
  - Agar `map.containsKey(target)` true ho, toh `indx = map.get(target)` nikaal kar `List.of(i, indx, j)` se `temp` list banate hain aur `ans.add(temp)` kar dete hain (yahan `indx` pehle aaya tha aur `j` baad mein, isliye `i < indx < j` order banta hai).
  - Iske baad `map.putIfAbsent(arr[j], j)` se `arr[j]` ka sabse pehla index `map` mein save karte hain taaki duplicate values aane par earlier index preserved rahe.
  - Loop khatam hone par `ans` return kar dete hain.

- **Edge Cases:**
  - Ek hi value multiple indices par repeat ho (jaise `arr[j]` baad mein wahi aaye jo pehle `map` mein tha) -> `putIfAbsent` earlier index `indx` ko overwrite nahi karta, aur `containsKey(target)` check `putIfAbsent` se pehle hone ke kaaran `arr[j]` khud se self-pair nahi banata.
  - Koi zero-sum triplet na mile -> empty list `[]` return hogi.
  - Array mein `0`s ya negative numbers hon -> `target = -(arr[i] + arr[j])` sign invert karke exact match dhoondhta hai.

- **Time & Space Complexity:**
  Time: `O(N^2)` (outer loop `O(N)` ke andar inner loop `O(N)` aur `HashMap` operations `O(1)` average) | Space: `O(N)` auxiliary space (`map` mein har `i` ke liye at most `N` entries store hoti hain; output `ans` alag se `O(K)` triplets hold karta hai).

### The "Why" Check
1. **Brute Force:**
   Teeno indices `i`, `j`, `k` (`0 <= i < j < k < n`) par three nested loops chala kar `arr[i] + arr[j] + arr[k] == 0` hone par `[i, j, k]` add karna (`O(N^3)`).
2. **Bottleneck:**
   Teesre index ko dhoondhne ke liye third nested loop chalane se `O(N^3)` time lagta tha.
3. **Optimization:**
   `arr[i]` aur `arr[j]` fix karke `-(arr[i] + arr[j])` ke index ka `O(1)` `HashMap` lookup karne se time `O(N^3)` se `O(N^2)` ho jaata hai.