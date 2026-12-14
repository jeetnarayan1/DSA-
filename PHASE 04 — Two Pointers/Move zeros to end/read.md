## Move All Zeros to End (In-Place Swap Two-Pointer Approach)

- **Trigger (Pehchan):**
  Array ke saare `0`s ko end mein shift karna ho,
  non-zero elements ka relative order barabar
  rakhna ho, aur kaam **`O(1)` extra space**
  mein in-place karna ho -> **In-Place Swap +
  Write Pointer (`pointer`)** (`pointer` ko `0`
  se shuru karke har `arr[i] != 0` par `arr[pointer]`
  aur `arr[i]` ko swap karna aur `pointer++`
  karna).

- **Variables:**
  - `n`: input array `arr` ki length
    (`arr.length`).
  - `pointer`: next non-zero element ko rakhne
    ki target index (`0` se start hota hai;
    `0` se `pointer - 1` tak non-zero elements
    placed rehte hain).
  - `i`: `0` se `n - 1` tak array scan karne wala
    read index.
  - `temp`: `arr[pointer]` aur `arr[i]` ki values
    swap karne ke liye temporary integer variable.

- **Core Logic:**
  - `pointer = 0` set karte hain jo us position
    ko point karta hai jahan agla non-zero element
    aana chahiye.
  - `for (int i = 0; i < n; i++)` loop mein jab
    bhi `arr[i] != 0` milta hai:
    - `arr[pointer]` aur `arr[i]` ko `temp` ke
      through swap karte hain.
    - `pointer++` karte hain taaki agla non-zero
      element uske baad waali jagah par aaye.
  - Jab `i` aage badhta hai aur `arr[i] == 0`
    hota hai, toh `pointer` wahi ruka rehta hai;
    isliye jab baad mein koi non-zero `arr[i]`
    milta hai, toh swap hone par `0` aage shift
    ho jaata hai aur non-zero element `pointer`
    par aa jaata hai.
  - Loop khatam hone par saare non-zeros apne
    order mein aage aur saare `0`s peeche aa
    jaate hain.

- **Edge Cases:**
  - `pointer == i` ho (jaise shuru mein koi `0`
    na ho) -> element khud ke saath swap hota hai
    aur value wahi rehti hai, phir `pointer++`
    hota hai.
  - Saare elements `0` hon -> `arr[i] != 0` kabhi
    true nahi hoga, koi swap nahi hoga, aur array
    `0`s ke saath wahi rahega.
  - Saare elements non-zero hon -> har step par
    self-swap hoga aur order bilkul same rahega.

- **Time & Space Complexity:**
  Time: `O(N)` (single pass over `N` elements
  with `O(1)` swap per non-zero element) |
  Space: `O(1)` (in-place modification, sirf
  `n`, `pointer`, `i`, `temp` variables use hote
  hain).

### The "Why" Check
1. **Brute Force / Extra List:**
   `ArrayList` mein non-zeros collect karke baaki
   jagah `0`s bharna (`O(N)` time, par `O(N)`
   extra space) ya har `0` milne par baaki
   elements shift karna (`O(N^2)` time).
2. **Bottleneck:**
   Extra `ArrayList` se `O(N)` space lagti thi,
   aur shifting mein `O(N^2)` time lagta tha.
3. **Optimization:**
   `pointer` write index ke saath `arr[i] != 0`
   par in-place swap karne se `O(N)` time aur
   `O(1)` space mein zeros end mein move ho
   jaate hain.