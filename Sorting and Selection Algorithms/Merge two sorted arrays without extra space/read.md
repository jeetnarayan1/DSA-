## Merge Two Sorted Arrays In-Place (`O(1)` Auxiliary Space)

- **Trigger (Pehchan):**
  Do pehle se sorted arrays (`a` aur `b`) ko
  aapas mein merge karke aisi state mein laana ho
  ki dono milkar overall sorted sequence banayein,
  pehle `m` elements `a` mein aur baaki `n` elements
  `b` mein rahein, aur extra array space `O(1)`
  rakhi jaaye -> **End-of-`a` vs. Start-of-`b`
  Swap + Individual Sort** (`a` ke sabse bade
  elements ko `b` ke sabse chhote elements se swap
  karna aur phir dono ko alag-alag sort karna).

- **Variables:**
  - `m`: array `a` ki length.
  - `n`: array `b` ki length.
  - `left`: array `a` mein peeche se (largest
    side se) aane wala pointer (`m - 1` se shuru
    hokar `0` ki taraf jaata hai).
  - `right`: array `b` mein aage se (smallest
    side se) aane wala pointer (`0` se shuru hokar
    `n - 1` ki taraf jaata hai).
  - `temp`: `a[left]` aur `b[right]` ko swap karte
    waqt temporary storage variable.

- **Core Logic:**
  - Kyunki `a` aur `b` pehle se sorted hain, `a` ke
    end (`left`) par uske sabse bade elements hain
    aur `b` ke start (`right`) par uske sabse
    chhote elements hain.
- Jab tak `a[left] > b[right]` ho, dono ko swap
    karte hain taaki chhote elements `a` ki taraf
    aur bade elements `b` ki taraf chale jaayein,
    phir `left--` aur `right++` karte hain.
- Jaise hi `a[left] <= b[right]` aaye, matlab ab
    `a` ke bache hue sabhi elements `b` ke bache
    hue sabhi elements se chhote ya barabar hain,
    isliye loop `break` ho jaata hai; aakhir mein
    `a` aur `b` dono ko alag-alag `Arrays.sort` se
    sort kar dete hain.

- **Edge Cases:**
  - `a` ke sabhi elements `b` ke sabse chhote
    element se bhi chhote ya barabar hon -> pehle
    hi comparison mein `a[left] <= b[right]` aayega,
    loop turant break hoga aur koi swap nahi hoga.
  - `a` ke sabhi elements `b` ke sabse bade
    element se bhi bade hon -> `min(m, n)` swaps
    ke baad elements transfer honge aur dono arrays
    sort hokar sahi partition bana lenge.
  - Kisi ek array ki length `1` ho -> `while`
    boundary (`left >= 0 && right < n`) single
    comparison ke baad safely ruk jaayegi.

- **Complexity:**
  Time: `O(min(m, n) + m log m + n log n)` (swap
  loop maximum `min(m, n)` baar chalta hai aur phir
  dono arrays sort hote hain) | Space: `O(1)`
  auxiliary (alag se `n + m` size ka merged array
  nahi banaya gaya)

### The "Why" Check
1. **Brute Force:**
   Ek naya `m + n` size ka array banakar dono
   arrays ke elements copy karna aur sort karna
   (`O((m + n) log(m + n))` time aur `O(m + n)`
   space).
2. **Bottleneck:**
   `O(m + n)` extra space lagti thi, jabki humein
   sirf `m` aur `n` sizes ke do distinct blocks
   mein sahi elements pahunchane the.
3. **Optimization:**
   `a` ke end aur `b` ke start se swap karke galat
   side wale bade/chhote elements ko apni-apni
   side bhej dene se alag merge buffer ki zaroorat
   khatam ho jaati hai, aur alag-alag sorting se
   dono arrays apne-apne range mein sorted ho jaate
   hain.

---