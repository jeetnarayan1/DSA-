## Longest Consecutive Sequence (HashSet + Sequence-Start Anchor)

- **Trigger (Pehchan):**
  Unsorted array mein sabse lambi consecutive
  integers ki sequence (`x, x+1, x+2, ...`) ki
  length nikalni ho bina array ko sort kiye (`O(N)`
  target) -> **HashSet + Start-of-Sequence Check
  (`!set.contains(val - 1)`)** (saare numbers
  `HashSet` mein daalna, sirf un `val` se forward
  streak ginna jinka predecessor `val - 1` set mein
  maujood na ho).

- **Variables:**
  - `set`: `HashSet<Integer>` jisme `nums` ke saare
    unique elements store hote hain taaki `val - 1`
    aur `curr` ki membership `O(1)` average time
    mein check ho sake.
  - `val`: `nums` mein input element aur `set` ke
    `for-each` loop mein candidate sequence element.
  - `res`: abhi tak mili sabse lambi consecutive
    sequence ki maximum length (`0` se shuru).
  - `count`: current sequence ki length (`0` se shuru
    aur `while` loop mein har present element par
    `1` se badhti hai).
  - `curr`: sequence ko aage (`curr++`) badhate hue
    check karne wala current integer (`val` se shuru).

- **Core Logic:**
  - Pehle `for (int val : nums)` se `nums` ke sabhi
    elements `set.add(val)` karte hain (duplicates
    automatically hat jaate hain).
  - Phir `for (int val : set)` mein check karte
    hain: kya `!set.contains(val - 1)` hai?
    - Agar `val - 1` `set` mein hai, toh `val` kisi
      lambhi sequence ke beech mein aa raha hai—ise
      skip karte hain taaki beech se dobara streak
      na gini jaaye.
    - Agar `!set.contains(val - 1)` true hai, toh
      `val` ek nayi consecutive sequence ka start
      point hai: `curr = val`, `count = 0` lekar
      jab tak `set.contains(curr)` mile, `count++`
      aur `curr++` karte hain.
  - Sequence khatam hone par `res = Math.max(res, count)`
    se maximum length update karte hain, aur loop
    khatam hone par `res` return karte hain.

- **Edge Cases:**
  - Empty array (`nums.length == 0`) -> `set` khali
    rahega, loops nahi chalenge, aur `0` return
    hoga.
  - Duplicate numbers hon (jaise `[100, 4, 200, 1, 3, 2, 2]`)
    -> `HashSet` extra `2` ko ignore kar deta hai,
    isliye `[1, 2, 3, 4]` ki length `4` hi aati hai.
  - Negative numbers, `0`, ya single element hon
    -> `val - 1` (`-1` ke liye `-2`) aur `curr++`
    dono par sahi kaam karta hai.

- **Time & Space Complexity:**
  Time: `O(N)` (har number `set` mein ek hi baar
  insert hota hai, aur `while` loop sirf sequence
  start points par chalta hai—har element max `2`
  baari `set.contains` mein aata hai) | Space:
  `O(N)` (`HashSet` mein `N` unique elements
  store karne ke liye).

### The "Why" Check
1. **Brute Force:**
   Har element `x` ko sequence start maan kar
   `x + 1, x + 2, ...` ko `nums` mein linear
   search se baar-baar dhundhna (`O(N^3)` ya
   `O(N^2)`).
2. **Bottleneck:**
   Har element se aage ke consecutive numbers
   dhundhne ke liye baar-baar array scan karna
   padta tha, aur middle elements se bhi same
   sub-sequences dobara count ho sakti thin.
3. **Optimization:**
   `HashSet` se `O(1)` lookup aur `!set.contains(val - 1)`
   guard se sirf actual sequence starts se forward
   walk karne se poora kaam linear `O(N)` time mein
   ho jaata hai.

---