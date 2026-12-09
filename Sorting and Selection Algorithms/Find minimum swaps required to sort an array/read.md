## Minimum Swaps to Sort an Array (Cycle Decomposition)

- **Trigger (Pehchan):**
  Unsorted array ko ascending/sorted order mein
  laane ke liye **minimum number of swaps**
  nikalne hon (kisi bhi do indices ko swap karne
  ki azaadi ho) -> **Index Pairing + Sort +
  Cycle Length (`cycleSize - 1`)** (har element
  ke saath uska original index jodd kar sort
  karna, phir permutation cycles gin kar har cycle
  mein `cycleSize - 1` swaps add karna).

- **Variables:**
  - `n`: array ki kul length (`arr.length`).
  - `paired`: `n x 2` array jisme `paired[i][0]`
    value (`arr[i]`) aur `paired[i][1]` uska
    original index `i` store karta hai.
  - `visited`: `boolean[n]` array jo track karta
    hai ki kaun sa index kisi cycle mein count ho
    chuka hai.
  - `swaps`: total minimum swaps ka accumulator.
  - `i`: `0` se `n - 1` tak cycles dhoondhne wala
    outer index.
  - `j`: ek cycle ke andar original index chain
    follow karne wala pointer (`j = paired[j][1]`).
  - `cycleSize`: current cycle mein kitne elements
    phase hue hain unki count.

- **Core Logic:**
  - Har element `(arr[i], i)` ko `paired` mein
    store karke `paired[0]` (value) ke hisaab se
    ascending sort karte hain—ab index `i` par jo
    element baitha hai, uska original location
    `paired[i][1]` hai.
  - `i = 0` se `n - 1` ke loop mein `visited[i]`
    true ho ya `paired[i][1] == i` (element
    pehle se sahi jagah par hai), toh `continue`
    karte hain.
  - Warna `j = i` se `while (!visited[j])` chalate
    hain: `visited[j] = true` mark karke `j = paired[j][1]`
    se agle element ke original index par jaate
    hain aur `cycleSize++` badhate hain; cycle
    khatam hone par `swaps += (cycleSize - 1)`
    add karke `swaps` return karte hain.

- **Edge Cases:**
  - Array already sorted ho -> har index ke liye
    `paired[i][1] == i` hoga, `continue` chalega,
    aur `0` swaps return honge.
  - Do elements aapas mein swapped hon (2-cycle) ->
    `cycleSize = 2` milega aur `2 - 1 = 1` swap
    add hoga.
  - Duplicate values hon -> `Integer.compare(a[0], b[0])`
    se sort hone ke baad `visited` array kisi bhi
    index ko dobara visit nahi karne deta, isliye
    cycle count galat nahi hota.

- **Complexity:**
  Time: `O(N log N)` (`Arrays.sort` mein `O(N log N)`
  aur cycle traversal mein `O(N)` total visits) |
  Space: `O(N)` (`paired` `n x 2` array aur
  `visited` `boolean[n]` array)

### The "Why" Check
1. **Brute Force:**
   Har step par misplaced elements ke sabhi
   possible swaps explore karna (BFS/DFS/backtracking)
   ya baar-baar minimum/maximum dhoondh kar swap
   karna (`O(N^2)` ya exponential).
2. **Bottleneck:**
   Random swaps ya selection sort mein aise swaps
   bhi ho jaate hain jo optimal cycle path par
   nahi le jaate, aur unvisited states baar-baar
   check hoti hain.
3. **Optimization:**
   Sorted position aur original index `paired[i][1]`
   ke beech ki closed permutation cycles nikaal
   kar har `k`-length cycle ko seedha `k - 1`
   swaps mein resolve karne se minimum swaps
   `O(N log N)` mein mil jaate hain.

---