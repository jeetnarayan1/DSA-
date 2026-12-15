## Three-Way Partitioning of an Array Around a Range `[a, b]` (Dutch National Flag Three-Pointer Approach)

- **Trigger (Pehchan):**
  Array (`arr`) ko **teen parts** mein partition karna
  ho: pehle `< a` wale elements, beech mein `[a, b]`
  range wale elements (`a <= x <= b`), aur aakhir
  mein `> b` wale elements -> **Dutch National Flag
  Three-Pointer Partition (`low`, `mid`, `high`)**
  (`arr[mid] < a` par `swap(arr, low++, mid++)`,
  `arr[mid] > b` par `swap(arr, mid, high--)`
  aur `mid` ko bina badhaye swapped element check
  karna, aur `a <= arr[mid] <= b` par `mid++`
  karna).

- **Variables:**
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `low`: `< a` elements ke region ki next write
    boundary (`0` se start hota hai; `0` se `low - 1`
    tak `< a` elements rehte hain).
  - `mid`: current element scan pointer (`0` se
    start hota hai; `low` se `mid - 1` tak `[a, b]`
    range ke elements rehte hain).
  - `high`: `> b` elements ke region ki current
    boundary (`n - 1` se start hota hai; `high + 1`
    se `n - 1` tak `> b` elements rehte hain).
  - `swap(arr, i, j)`: `arr[i]` aur `arr[j]` ko
    `temp` variable ke through in-place swap
    karne ka helper method.

- **Core Logic:**
  - `low = 0`, `mid = 0`, aur `high = n - 1` se
    shuru karke `while (mid <= high)` loop chalate
    hain:
    - Agar `arr[mid] < a` ho, toh is element ko
      left `< a` region mein bhejne ke liye
      `swap(arr, low, mid)` karte hain aur dono
      `low++` aur `mid++` badhate hain (kyunki
      `low` se aane wala element `mid` ke pehle hi
      scan ho chuka hota hai).
    - Agar `arr[mid] > b` ho, toh is element ko
      right `> b` region mein bhejne ke liye
      `swap(arr, mid, high)` karte hain aur `high--`
      ghatate hain—par `mid` ko abhi nahi badhate
      kyunki `high` se aaya naya element abhi
      uninspected hai.
    - Warna (`a <= arr[mid] <= b`), element apni
      sahi middle range mein hai, isliye sirf
      `mid++` karte hain.
  - Loop `mid > high` hote hi ruk jaata hai aur
    `arr` teen zones (`< a`, `[a, b]`, `> b`) mein
    partition ho chuka hota hai.

- **Edge Cases:**
  - Saare elements `< a`, ya saare `[a, b]` mein,
    ya saare `> b` hon -> `mid <= high` condition
    sabhi cases ko safely handle karti hai aur
    bina out-of-bounds access ke partition karti
    hai.
  - `a == b` ho -> `[a, b]` single value `a` ban
    jaayegi; `< a`, `== a`, aur `> a` ke hisaab
    se exact three-way partition hoga.
  - Empty array (`n == 0`) ya single element (`n == 1`)
    -> loop minimally/safely chal kar return hoga.

- **Time & Space Complexity:**
  Time: `O(N)` (har step mein ya toh `mid++`
  hota hai ya `high--` ghatta hai, isliye maximum
  `N` iterations) | Space: `O(1)` (in-place swaps
  aur sirf constant integer variables use hote
  hain).

### The "Why" Check
1. **Brute Force / Extra Array:**
   Teen alag lists ya naya array banakar pehle
   `< a`, phir `[a, b]`, aur aakhir mein `> b`
   elements copy karna (`O(N)` time, par `O(N)`
   extra space).
2. **Bottleneck:**
   Extra lists/array banane se `O(N)` memory
   lagti thi, jabki sorting karne par `O(N log N)`
   time lagta hai aur internal order ki zaroorat
   bhi nahi hoti.
3. **Optimization:**
   Dutch National Flag (`low`, `mid`, `high`)
   three-pointer technique se `O(N)` time aur
   `O(1)` extra space mein in-place three-way
   partition ho jaata hai.