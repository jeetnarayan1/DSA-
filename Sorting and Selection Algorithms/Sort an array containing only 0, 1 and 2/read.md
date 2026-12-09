The problem is similar to "Segregate 0s and 1s in an array". The idea is to sort the array of size n 
using three pointers: lo = 0, mid = 0 and hi = n - 1 such that the array is divided into 4 parts -

arr[0 .. lo - 1] -> All 0s
arr[lo .. mid - 1] -> All 1s
arr[mid .. hi] -> Unprocessed elements (unknown)
arr[hi + 1 .. n - 1] -> All 2s
Here,

lo is the index where the next 0 should be placed,
mid is the current element being checked,
hi is the index where the next 2 should be placed.

## Sort 0s, 1s, and 2s (Dutch National Flag Algorithm)

- **Trigger (Pehchan):**
  Array mein sirf teen distinct values (`0`, `1`,
  `2`) hon aur unhe single pass mein `O(1)` extra
  space ke saath in-place sort karna ho ->
  **Three-Pointer Dutch National Flag Partition**
  (`lo`, `mid`, `hi` pointers se `0`s ko left,
  `1`s ko middle, aur `2`s ko right zone mein
  settle karna).

- **Variables:**
  - `n`: array ki kul length (`arr.length`).
  - `lo`: `0`s ke sorted left boundary ka index
    (`0` se shuru).
  - `mid`: current element scan/evaluate karne wala
    pointer (`0` se shuru; `lo` se `hi` ke beech
    ka uninspected region track karta hai).
  - `hi`: `2`s ke sorted right boundary ka index
    (`n - 1` se shuru).
  - `temp`: `arr[mid]` ko `arr[lo]` ya `arr[hi]`
    se swap karte waqt temporary variable.

- **Core Logic:**
  - Jab tak `mid <= hi` hai, `arr[mid]` ko check
    karte hain:
    - Agar `arr[mid] == 0` ho, toh `arr[mid]` aur
      `arr[lo]` swap karte hain, aur dono `mid++`
      aur `lo++` aage badhate hain (kyunki `lo` se
      `mid` ke beech `1`s hotay hain, isliye swap
      ke baad `mid` par aaya element valid hota
      hai).
    - Agar `arr[mid] == 1` ho, toh koi swap nahi
      karte aur sirf `mid++` aage badhate hain.
    - Agar `arr[mid] == 2` (`else`) ho, toh
      `arr[mid]` aur `arr[hi]` swap karke `hi--`
      peeche laate hain, lekin `mid` ko nahi
      badhate kyunki `hi` se aaya naya element
      abhi uninspected hai (`mid <= hi` mein check
      hona baaki hai).

- **Edge Cases:**
  - Array mein sirf ek hi value ho (jaise sab `0`s,
    sab `1`s, ya sab `2`s) -> pointers apni-apni
    boundary par safely ruk jaate hain aur output
    sahi rehta hai.
  - Array already sorted (`0`s, phir `1`s, phir
    `2`s) ho -> `0`s aur `1`s par `mid` aage
    badhta hai aur `2`s par `hi` peeche aata hai,
    single pass mein kaam ho jaata hai.
  - Empty ya single-element array (`n == 0` ya
    `n == 1`) -> `mid <= hi` condition loop ko
    safe boundary ke andar rakhti hai.

- **Complexity:**
  Time: `O(N)` (har step mein `mid++` ya `hi--`
  se `hi - mid` range ghat-ta hai, maximum `N`
  iterations) | Space: `O(1)` (in-place swaps aur
  constant pointer variables)

### The "Why" Check
1. **Brute Force:**
   General sorting (`O(N log N)`) lagana ya do
   passes mein `0`s, `1`s, `2`s ki count nikaal kar
   array ko overwrite karna.
2. **Bottleneck:**
   General sorting mein `O(N log N)` time lagta
   hai, aur counting sort mein array ko do baar
   traverse karna padta hai.
3. **Optimization:**
   `lo`, `mid`, aur `hi` ke saath ek hi `mid <= hi`
   pass mein teeno zones ko in-place partition
   karne se `O(N)` time aur `O(1)` space mil jaati
   hai.

---