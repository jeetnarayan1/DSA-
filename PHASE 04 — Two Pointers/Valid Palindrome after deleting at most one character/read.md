## Valid Palindrome II — At Most One Character Deletion (Two Pointers + Two Sub-Range Checks)

- **Trigger (Pehchan):**
  String `s` ko **zyada se zyada ek character**
  delete karke palindrome banana ho aur check
  karna ho ki kya ye possible hai -> **Two
  Pointers (`i` start se, `j` end se) + Two
  Branch Checks on First Mismatch (`(i + 1, j)`
  and `(i, j - 1)`)** (jab `first != second`
  aaye, toh ek baar `i` ko skip karke `(l1 = i + 1, r1 = j)`
  aur ek baar `j` ko skip karke `(l2 = i, r2 = j - 1)`
  par palindrome check karna; kisi ek side mein
  bhi match ho jaaye toh `true`, warna `false`).

- **Variables:**
  - `n`: input string `s` ki length (`s.length()`).
  - `i`: outer left pointer (`0` se start hota hai,
    aage badhta hai).
  - `j`: outer right pointer (`n - 1` se start hota
    hai, peeche aata hai).
  - `first`: `s.charAt(i)` par current left
    character.
  - `second`: `s.charAt(j)` par current right
    character.
  - `l1`, `r1`: `s.charAt(i)` ko delete karne ke
    baad bache substring `[i + 1 .. j]` ko
    check karne wale pointers (`i + 1` aur `j`
    se start).
  - `l2`, `r2`: `s.charAt(j)` ko delete karne ke
    baad bache substring `[i .. j - 1]` ko
    check karne wale pointers (`i` aur `j - 1`
    se start).

- **Core Logic:**
  - `i = 0` aur `j = n - 1` se shuru karke
    `while (i <= j)` loop chalate hain:
    - `first = s.charAt(i)` aur `second = s.charAt(j)`
      nikalte hain.
    - Agar `first == second` ho, toh dono characters
      match kar rahe hain—`i++` aur `j--` karke
      andar badhte hain.
    - Agar `first != second` ho, toh hamare paas
      sirf **ek** deletion ka option hai:
      1. `l1 = i + 1, r1 = j` set karke `while (l1 < r1 && s.charAt(l1) == s.charAt(r1))`
         se `i` waala character skip karke check
         karte hain.
      2. `l2 = i, r2 = j - 1` set karke `while (l2 < r2 && s.charAt(l2) == s.charAt(r2))`
         se `j` waala character skip karke check
         karte hain.
      - Agar pehle branch mein `l1 >= r1` ho jaaye
        ya doosre branch mein `l2 >= r2` ho jaaye,
        toh kam se kam ek side ka remaining part
        palindrome hai—`return (l1 >= r1 || l2 >= r2)`
        se `true` ya `false` return kar dete hain.
  - Agar poore loop mein ek bhi mismatch na aaye,
    toh `s` pehle se hi palindrome hai—`return true`
    karte hain.

- **Edge Cases:**
  - String pehle se hi palindrome ho (jaise `"racecar"`
    ya `"a"`) -> `first == second` chalta rahega
    aur `true` return hoga (`0` deletions).
  - Ek character hatane par palindrome ban jaaye
    (jaise `"abca"` -> `'c'` ya `'b'` hatane par
    `"aba"` / `"aca"`) -> mismatch par ek branch
    `l >= r` par pahunch jaayegi aur `true` return
    hoga.
  - Ek se zyada characters hatane paden (jaise
    `"abc"`) -> dono branches `l1 < r1` aur `l2 < r2`
    par ruk jaayengi aur `false` return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (main two-pointer scan `O(N)`
  hai, aur mismatch aane par dono sub-checks
  milakar bhi maximum `N` comparisons karte hain)
  | Space: `O(1)` (sirf integer aur char
  variables use ho rahe hain, koi extra string
  ya array nahi).

### The "Why" Check
1. **Brute Force:**
   Har index `idx` (`0` se `n - 1`) ko hata kar
   bache hue string ka naya palindrome check
   karna (`O(N^2)`).
2. **Bottleneck:**
   Har character ko alag-alag delete karke
   poore string ko dobara check karne se `O(N^2)`
   time lagta tha, jabki mismatch hamesha `i` aur
   `j` ke beech hi pehli baar aata hai.
3. **Optimization:**
   Dono ends se `i` aur `j` chalakar pehle
   mismatch par sirf do possibilities `(i + 1, j)`
   aur `(i, j - 1)` check karne se `O(N)` time
   aur `O(1)` space mein answer mil jaata hai.