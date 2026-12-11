## Count Pairs with Given Sum (Single-Pass HashMap Frequency Complement)

- **Trigger (Pehchan):**
  Unsorted array mein aise total pairs `(i, j)`
  (`i < j`) ginne hon jinka sum `target` ke
  barabar ho -> **Single-Pass HashMap Frequency
  Lookup (`target - ele`)** (current `ele` ke
  liye `target - ele` ki pehle aa chuki count
  `map.get(target - ele)` ko `count` mein jodna,
  phir `ele` ki frequency `map` mein update karna).

- **Variables:**
  - `count`: valid pairs ki kul sankhya (`0` se
    shuru).
  - `map`: `HashMap<Integer, Integer>` jo abhi tak
    dekhe gaye elements ki frequency store karta
    hai.
  - `ele`: `arr` ke `for-each` loop mein current
    element (`target - ele` complement check karne
    ke liye).

- **Core Logic:**
  - `arr` ke har `ele` par `if (map.containsKey(target - ele))`
    check karte hain: agar `target - ele` pehle aa
    chuka hai, toh jitni baar wo pehle aaya hai
    (`map.get(target - ele)`), utne naye pairs
    current `ele` ke saath ban jaate hain, isliye
    `count += map.get(target - ele)` karte hain.
  - Iske baad `map.put(ele, map.getOrDefault(ele, 0) + 1)`
    se `ele` ko `map` mein add/increment karte hain
    (pehle `count` badhane se same element khud
    ke saath pair nahi banta, aur agar baad mein
    same value aaye toh ab `ele` bhi count mein
    shaamil ho jaata hai).
  - Loop khatam hone par `count` return kar dete
    hain.

- **Edge Cases:**
  - Duplicate elements se pair ban raha ho (jaise
    `target = 6` aur array `[3, 3, 3]` ho) ->
    pehla `3` `map` mein `1` hota hai, dusre `3`
    par `count += 1`, teesre `3` par `count += 2`
    hokar total `3` pairs (`3C2`) sahi aate hain.
  - Negative numbers, `0`, ya negative `target`
    hon -> `target - ele` aur `HashMap` dono par
    sahi kaam karta hai.
  - Koi valid pair na ho -> `count` `0` return
    hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (single pass + `O(1)` average
  `HashMap` lookup/insert) | Space: `O(N)`
  (`HashMap` mein distinct elements ki count
  store karne ke liye).

### The "Why" Check
1. **Brute Force:**
   Nested loops (`i` aur `j > i`) chala kar har
   pair mein `arr[i] + arr[j] == target` check
   karna aur `count++` badhana (`O(N^2)`).
2. **Bottleneck:**
   Har element `arr[i]` ke liye aage ke sabhi
   elements ko scan karne se `O(N^2)` time lagta
   tha.
3. **Optimization:**
   Seen complements ki frequencies `map` mein
   rakh kar `map.get(target - ele)` se `O(1)`
   mein saare valid pairs ek saath `count` mein
   jod lete hain, jisse single `O(N)` pass mein
   answer mil jaata hai.

---