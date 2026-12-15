## Container With Most Water (Two Pointers from Both Ends)

- **Trigger (Pehchan):**
  Array (`arr`) mein do vertical lines (`left`
  aur `right`) chunni hon jinka height `Math.min(arr[left], arr[right])`
  aur width `right - left` ho, taaki unke beech
  banne wala container **maximum water** store
  kar sake -> **Two Pointers (`left` start se,
  `right` end se) + Move Shorter Line** (`diff = right - left`
  aur `amount = Math.min(arr[left], arr[right]) * diff`
  se `maxAmount` update karna, aur width kam hone
  par height badhane ki ummeed mein `arr[left] < arr[right]`
  par `left++` ya warna `right--` karna).

- **Variables:**
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `left`: left pointer (`0` se start hota hai,
    aage badhta hai).
  - `right`: right pointer (`n - 1` se start hota
    hai, peeche aata hai).
  - `maxAmount`: abhi tak milne wala maximum
    water area (`0` se shuru).
  - `diff`: dono pointers ke beech ki horizontal
    distance / width (`right - left`).
  - `amount`: current `(left, right)` pair se
    banne wala water volume (`Math.min(arr[left], arr[right]) * diff`).

- **Core Logic:**
  - Agar `n == 1` ho, toh koi do lines nahi ban
    sakti, isliye turant `0` return karte hain.
  - `left = 0` aur `right = n - 1` se shuru karke
    `while (left < right)` loop chalate hain:
    - `diff = right - left` aur `amount = Math.min(arr[left], arr[right]) * diff`
      nikalte hain (kyunki paani chhoti line ki
      height tak hi ruk sakta hai).
    - `maxAmount = Math.max(amount, maxAmount)` se
      maximum area update karte hain.
    - Agar `arr[left] < arr[right]` ho, toh
      `left++` karte hain; warna `right--` karte
      hain—kyunki jab width (`diff`) har step
      mein `1` ghatti hai, toh area badhane ka
      ek hi chance hai ki chhoti line ko hata
      kar shayad koi unchi line mil jaaye.
  - Loop khatam hone par `maxAmount` return kar
    dete hain.

- **Edge Cases:**
  - `n == 1` ho -> `0` return hota hai.
  - Do lines ki height barabar ho (`arr[left] == arr[right]`)
    -> `else` branch chalegi aur `right--` hoga
    (kyunki dono mein se kisi ek ko move karne
    par hi naya pair milega).
  - Saari heights `0` hon ya `n == 2` ke saath
    `arr = [1, 1]` ho -> `amount = 1 * 1 = 1`
    aur `maxAmount = 1` return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (har step mein `left++` ya
  `right--` hota hai, isliye maximum `N - 1`
  iterations) | Space: `O(1)` (sirf constant
  integer variables use ho rahe hain, koi extra
  array ya map nahi).

### The "Why" Check
1. **Brute Force:**
   Har pair `(i, j)` (`0 <= i < j < n`) par
   nested loop chala kar `Math.min(arr[i], arr[j]) * (j - i)`
   ka maximum nikalna (`O(N^2)`).
2. **Bottleneck:**
   Saare `(i, j)` pairs check karne se `O(N^2)`
   time lagta tha, jabki badi line ko rok kar
   chhoti line ko andar move karne par jo pairs
   chhote jaate hain unka area kabhi bhi current
   `amount` se bada nahi ho sakta.
3. **Optimization:**
   Dono ends se `left` aur `right` pointers
   chalakar chhoti line wale pointer ko move
   karne se `O(N)` time aur `O(1)` space mein
   maximum water mil jaata hai.