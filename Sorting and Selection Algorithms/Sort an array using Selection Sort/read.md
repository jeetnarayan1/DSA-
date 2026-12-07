## Selection Sort

- **Trigger (Pehchan):**
  Unsorted array ke bache hue hisse mein se sabse
  chhota element chun kar usse current position par
  swap karte hue array ko in-place sort karna ho ->
  **Minimum Element Selection + Swap** (`mini` index
  track karke har pass mein minimum ko front mein
  laana).

- **Variables:**
  - `i`: current unsorted boundary ka start index
    (yahan par is pass ka sabse chhota element
    laakar rakhna hai).
  - `mini`: `i` se `n - 1` tak ki range mein ab tak
    mile sabse chhote element ka index.
  - `j`: unsorted portion mein minimum dhundhne
    wala scan pointer.
  - `temp`: `arr[i]` aur `arr[mini]` ko swap karte
    waqt temporary storage variable.

- **Core Logic:**
  - Outer loop `i` ko `0` se `n - 2` tak chalaate
    hain kyunki aakhiri element apne aap apni sahi
    jagah par aa jaata hai.
- Har pass mein `mini` ko `i` maan kar `i` se
    `n - 1` tak scan karte hain; jahan bhi `arr[j]`
    chhota mile, `mini` ko `j` update kar dete hain.
- Scan khatam hone ke baad `arr[i]` aur `arr[mini]`
    ko `temp` ke zariye swap karke smallest element
    ko `i` position par lock kar dete hain.

- **Edge Cases:**
  - Array pehle se sorted ho -> har pass mein `mini`
    `i` hi rahega aur khud ke saath swap hoga, par
    comparisons `O(N^2)` hi rahenge.
  - Array reverse-sorted ho -> har pass mein naya
    minimum milega aur swaps honge, time `O(N^2)`
    hi rahega.
  - Array mein duplicate elements hon -> strict
    `arr[j] < arr[mini]` rakhne se pehla minimum
    index hi chuna jaata hai.

- **Complexity:**
  Time: `O(N^2)` (har case mein lagbhag `n * (n - 1) / 2`
  comparisons hote hain) | Space: `O(1)` (in-place
  swapping aur constant extra variables)

### The "Why" Check
1. **Brute Force:**
   Har naye sorted element ke liye naya array
   banakar baar-baar minimum nikalte hue copy
   karna (`O(N^2)` time, `O(N)` space).
2. **Bottleneck:**
   Extra array lene se memory kharch hoti thi, aur
   har step mein minimum element ko aage laane ke
   liye poore array ko shift karna padta tha.
3. **Optimization:**
   Sirf minimum ka index (`mini`) track karke direct
   swap karne se shifts aur extra array dono bach
   jaate hain, jisse space `O(1)` ho jaati hai (halanki
   comparisons `O(N^2)` hi rehte hain).

---