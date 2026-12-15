## Trapping Rain Water (Two Pointers with Left & Right Boundary Maxes)

- **Trigger (Pehchan):**
  Elevation / bar array (`arr`) mein baarish ka
  total trapped water nikalna ho, jahan kisi
  index par paani tabhi rukta hai jab uske
  left aur right dono taraf unchi boundary ho
  -> **Two Pointers (`i = 1` se, `j = n - 2` se) +
  Running Left & Right Max (`lMax`, `rMax`)**
  (`lMax <= rMax` hone par `i` side ka paani
  `Math.max(0, lMax - arr[i])` jodkar `lMax`
  update aur `i++`; warna `j` side ka paani
  `Math.max(0, rMax - arr[j])` jodkar `rMax`
  update aur `j--`).

- **Variables:**
  - `n`: elevation array `arr` ki length
    (`arr.length`).
  - `lMax`: left side (`0` se `i - 1` tak) ki
    abhi tak dekhi gayi maximum bar height
    (`arr[0]` se start hota hai).
  - `rMax`: right side (`n - 1` se `j + 1` tak)
    ki abhi tak dekhi gayi maximum bar height
    (`arr[n - 1]` se start hota hai).
  - `i`: left scan pointer (`1` se start hokar
    aage badhta hai).
  - `j`: right scan pointer (`n - 2` se start
    hokar peeche aata hai).
  - `water`: abhi tak collect hua kul trapped
    rainwater (`0` se shuru).

- **Core Logic:**
  - Agar `n == 1 || n == 2` ho, toh beech mein koi
    bar nahi hoti jahan paani ruk sake, isliye
    turant `0` return karte hain.
  - Kisi index par trapped water `min(leftMax, rightMax) - height`
    hota hai. Yahan `lMax` aur `rMax` dono sides
    ki boundary heights track karte hain:
    - Agar `lMax <= rMax` ho, toh `i` par paani
      `lMax` se limited hai (kyunki right taraf
      kam se kam `rMax` jitni oonchi deewar
      maujood hai). Isliye `water += Math.max(0, lMax - arr[i])`
      karte hain, `lMax = Math.max(arr[i], lMax)`
      update karte hain, aur `i++` karte hain.
    - Warna (`rMax < lMax`), `j` par paani `rMax`
      se limited hai. Isliye `water += Math.max(0, rMax - arr[j])`
      karte hain, `rMax = Math.max(arr[j], rMax)`
      update karte hain, aur `j--` karte hain.
  - `while (i <= j)` khatam hone par `water`
    return kar dete hain.

- **Edge Cases:**
  - Array length `1` ya `2` ho -> `0` return hota
    hai.
  - Bars ascending (`[1, 2, 3, 4]`) ya descending
    (`[4, 3, 2, 1]`) order mein hon -> koi
    gaddha (`valley`) nahi banta, `Math.max(0, ...)`
    `0` deta hai, aur `water = 0` return hota hai.
  - Beech mein deep valley ho (jaise `[3, 0, 2, 0, 4]`)
    -> `lMax` aur `rMax` ke comparison se har
    index ka trapped water sahi add hokar `7`
    aata hai.

- **Time & Space Complexity:**
  Time: `O(N)` (har iteration mein ya toh `i++`
  ya `j--` hota hai, isliye single pass mein
  poora array cover hota hai) | Space: `O(1)`
  (prefix max aur suffix max arrays ke bina
  sirf constant integer variables use ho rahe
  hain).

### The "Why" Check
1. **Brute Force:**
   Har index `i` (`1` se `n - 2`) ke liye left
   mein `0..i` ka max aur right mein `i..n-1` ka
   max alag loops se nikal kar `min(leftMax, rightMax) - arr[i]`
   jodna (`O(N^2)`).
2. **Bottleneck:**
   Har index par left/right max dobara nikalne
   se `O(N^2)` time lagta tha, aur precomputed
   `leftMax[]` / `rightMax[]` arrays banane se
   `O(N)` extra space lagti thi.
3. **Optimization:**
   Dono ends se `i` aur `j` pointers ke saath
   `lMax` aur `rMax` maintain karne se `O(N)`
   time aur `O(1)` space mein total trapped
   water calculate ho jaata hai.