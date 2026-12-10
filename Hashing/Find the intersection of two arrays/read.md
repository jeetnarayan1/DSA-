## Array Intersection (HashSet Lookup + Seen-Set Deduplication)

- **Trigger (Pehchan):**
  Do arrays (`a` aur `b`) ke common elements
  nikalne hon aur result mein har common element
  sirf **ek baar** (unique) aana chahiye ->
  **HashSet Membership + Seen-Set Deduplication**
  (`a` ke elements ko `setA` mein daalna, phir
  `b` scan karke `setA.contains(ele) && !setB.contains(ele)`
  par `setB` aur `ans` mein add karna).

- **Variables:**
  - `setA`: `HashSet<Integer>` jisme array `a` ke
    unique elements store hote hain.
  - `setB`: `HashSet<Integer>` jo track karta hai
    ki `b` ke kaun se common elements `ans` mein
    pehle hi add ho chuke hain.
  - `ans`: final `ArrayList<Integer>` jisme unique
    intersecting elements store hote hain.
  - `ele`: `a` aur `b` ke `for-each` loops mein
    current element.

- **Core Logic:**
  - Pehle `for (int ele : a)` loop se `a` ke
    saare elements `setA` mein add karte hain taaki
    `b` ke elements ke liye `O(1)` average lookup
    mil sake.
  - Dusre `for (int ele : b)` loop mein har `ele`
    ke liye check karte hain: agar `setA.contains(ele)`
    true ho aur `!setB.contains(ele)` true ho
    (matlab common hai aur abhi tak result mein
    nahi aaya), toh `setB.add(ele)` aur `ans.add(ele)`
    karte hain.
  - Loop khatam hone par `ans` return kar dete
    hain.

- **Edge Cases:**
  - `a` ya `b` mein se koi bhi array empty ho ->
    `ans` khali return hoga.
  - `b` mein duplicate common elements hon ->
    `!setB.contains(ele)` dusri ya aage ki
    occurrences ko block kar deta hai, isliye
    har element `ans` mein sirf ek baar aata hai.
  - Koi common element na ho -> khali `ans` return
    hoga.

- **Complexity:**
  Time: `O(N + M)` (`N = a.length`, `M = b.length`
  ke saath linear passes aur `O(1)` average
  `HashSet` operations) | Space: `O(N + M)`
  (`setA`, `setB`, aur `ans` ke liye)

### The "Why" Check
1. **Brute Force:**
   Array `a` ke har element ke liye poore array
   `b` par nested loop chala kar match dhoondhna
   aur `ans` mein duplicate hone se bachne ke
   liye baar-baar `ans` scan karna (`O(N * M)`).
2. **Bottleneck:**
   Har element ke liye doosre array aur result
   list ko baar-baar scan karne se quadratic
   time (`O(N * M)`) lagta tha.
3. **Optimization:**
   `setA` se `O(1)` membership check aur `setB`
   se `O(1)` duplicate-skip milne se poora
   intersection `O(N + M)` time mein nikal aata
   hai.

---

## Array Intersection (Single-Set Lookup + `setA.remove(ele)` Deduplication)

- **Trigger (Pehchan):**
  Do arrays (`a` aur `b`) ke unique common elements
  nikalne hon aur ek alag `seen` set banane ke
  bajaye `setA` ko hi consume/deduplicate karte
  hue result banate hon -> **HashSet Membership +
  In-Place `remove(ele)` Deduplication** (`a`
  ko `setA` mein bharna, phir `b` scan karke
  `setA.contains(ele)` par `ans.add(ele)` aur
  `setA.remove(ele)` karna).

- **Variables:**
  - `setA`: `HashSet<Integer>` jisme pehle array `a`
    ke unique elements rakhe jaate hain aur match
    milne par `remove(ele)` se hataaye jaate
    hain.
  - `ans`: final `ArrayList<Integer>` jisme unique
    common elements store hote hain.
  - `ele`: `a` aur `b` ke `for-each` loops mein
    current element.

- **Core Logic:**
  - Pehle `for (int ele : a)` loop se `a` ke
    saare elements `setA` mein add karte hain.
  - Dusre `for (int ele : b)` loop mein jab
    `setA.contains(ele)` true ho, toh `ans.add(ele)`
    karte hain aur turant `setA.remove(ele)` chala
    dete hain.
  - `setA.remove(ele)` hatane se agar `ele` `b` mein
    aage dobara aaye toh `setA.contains(ele)` false
    hoga, isliye duplicate entry apne aap ruk
    jaati hai aur aakhir mein `ans` return hota hai.

- **Edge Cases:**
  - `b` mein koi common element multiple baar ho ->
    pehli baar `setA.remove(ele)` chalne ke baad
    baaki occurrences skip ho jaati hain.
  - `a` ya `b` empty ho ya koi common element na ho
    -> khali `ans` return hoga.
  - Negative numbers ya `0` hon -> `HashSet.contains`
    aur `remove` sab par `O(1)` average kaam karte
    hain.

- **Complexity:**
  Time: `O(N + M)` (`N = a.length`, `M = b.length`
  ke saath linear passes aur `O(1)` average
  `HashSet` operations) | Space: `O(N + K)`
  (`setA` ke liye `O(N)` aur `ans` ke liye
  `O(K)` jahan `K` common elements hain; extra
  `setB` bach gaya)

### The "Why" Check
1. **Brute Force:**
   Nested loops se `a` aur `b` ke har pair ko
   compare karna aur result mein duplicate check
   ke liye baar-baar scan karna (`O(N * M)`).
2. **Bottleneck:**
   Nested scanning mein `O(N * M)` time lagta
   tha, aur dusra `seen` set rakhne par extra
   hash-set memory lagti thi.
3. **Optimization:**
   `setA.contains(ele)` ke saath `setA.remove(ele)`
   karne se ek hi set se duplicate-free result
   `O(N + M)` time mein mil jaata hai aur `setB`
   ki extra space bach jaati hai.

---