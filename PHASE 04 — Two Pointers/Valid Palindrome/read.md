## Valid Palindrome Sentence (Two Pointers Skipping Non-Alphanumerics + Case-Insensitive Match)

- **Trigger (Pehchan):**
  String `s` mein punctuation, spaces, ya special
  characters ko ignore karke aur case-insensitivity
  (`A` == `a`) maante hue check karna ho ki `s`
  **palindrome** hai ya nahi -> **Two Pointers
  (`i` start se, `j` end se) + Skip Non-Alphanumeric
  Chars (`Character.isLetterOrDigit`) + Lowercase
  Comparison (`Character.toLowerCase`)**.

- **Variables:**
  - `n`: input string `s` ki length (`s.length()`).
  - `i`: left pointer (`0` se start hota hai,
    aage badhta hai).
  - `j`: right pointer (`n - 1` se start hota hai,
    peeche aata hai).
  - `first`: `s.charAt(i)` par maujood current
    left character.
  - `second`: `s.charAt(j)` par maujood current
    right character.

- **Core Logic:**
  - `i = 0` aur `j = n - 1` se shuru karke
    `while (i < j)` loop chalate hain:
    - `first = s.charAt(i)` aur `second = s.charAt(j)`
      nikalte hain.
    - Agar `first` letter ya digit nahi hai
      (`!Character.isLetterOrDigit(first)`), toh
      `i++` karke non-alphanumeric character skip
      karte hain.
    - Warna agar `second` letter ya digit nahi hai
      (`!Character.isLetterOrDigit(second)`), toh
      `j--` karke right side ka non-alphanumeric
      character skip karte hain.
    - Jab dono `first` aur `second` alphanumeric
      hon, toh `Character.toLowerCase(first) != Character.toLowerCase(second)`
      check karte hain—mismatch milte hi `return false`
      kar dete hain; warna dono pointers ko andar
      badhate hain (`i++`, `j--`).
  - Poora loop bina mismatch ke khatam ho jaaye
    toh `return true` kar dete hain.

- **Edge Cases:**
  - String mein sirf spaces/punctuation hon ya
    empty string `""` ho -> pointers cross kar
    jaayenge aur `true` return hoga.
  - Uppercase aur lowercase mix hon (jaise
    `"A man, a plan, a canal: Panama"`) ->
    `Character.toLowerCase` se dono `a` match
    honge aur `true` return hoga.
  - Numbers (`digits`) string mein hon (jaise
    `"0P"`) -> `Character.isLetterOrDigit` digits
    ko valid maanta hai, `'0' != 'p'` par
    `false` return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (har character ko `i` aur `j`
  pointers ek hi baar visit karte hain; `charAt`
  aur `Character` helper methods `O(1)` hain)
  | Space: `O(1)` (naya cleaned string ya extra
  array banaye bina sirf constant variables use
  ho rahe hain).

### The "Why" Check
1. **Brute Force / Extra String:**
   Pehle poore string `s` ko scan karke naya
   filtered lowercase string (`StringBuilder`)
   banana aur phir uska reverse ya two-pointer
   check karna (`O(N)` time, par `O(N)` extra
   space).
2. **Bottleneck:**
   Extra filtered string banane se `O(N)` memory
   lagti thi aur string ko do baar traverse
   karna padta tha.
3. **Optimization:**
   Original string `s` par directly `i` aur `j`
   two pointers chalakar non-alphanumeric chars
   skip karne aur lowercase mein compare karne
   se `O(N)` time aur `O(1)` extra space mein
   palindrome check ho jaata hai.