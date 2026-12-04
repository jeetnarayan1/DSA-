## Majority Element

- **Trigger (Pehchan):**
  Kisi element ki frequency array size ke half se
  zyada (strictly greater than half) ho toh usko
  dhundhna (`O(N)` time aur `O(1)` space mein) ->
  **Boyer-Moore Voting Algorithm**.

- **Variables:**
  - `candidate`: current potential majority element
    jo voting mein aage chal raha hai.
  - `count`: current `candidate` ki net vote balance
    (same element par badhta hai, alag element par
    ghatta hai).

- **Core Logic:**
  - Pehle pass mein har element par voting karke ek
    strong `candidate` nikalte hain: jab `count` zero
    ho jaye toh naye element ko `candidate` banakar
    `count` ko `1` set karte hain, `candidate` match
    kare toh `count` badhate hain, aur alag element
    milne par `count` ghata dete hain (kyunki alag
    elements ek-doosre ko cancel kar sakte hain, par
    true majority element ke paas extra votes bachenge).
  - Doosre pass mein `count` ko zero karke poore
    array mein `candidate` ki actual frequency count
    karte hain taaki verify ho sake ki wo strictly
    half se zyada baar aaya hai ya nahi.
  - Verification pass karne par `candidate` return
    karte hain, warna `-1` return karte hain.

- **Edge Cases:**
  - Koi majority element na ho -> pehle pass ka
    `candidate` zaroori nahi valid ho, isliye second
    verification pass ke baad `-1` return hoga.
  - Frequency exact half ke barabar ho -> majority
    condition strictly half se zyada hoti hai, isliye
    exact half hone par `-1` return hoga.
  - Array mein sirf 1 element ho -> wo element khud
    strictly half se zyada baar aata hai aur wahi
    return hoga.

- **Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har element ke liye doosra loop chala kar uski
   frequency count karna (`O(N^2)`).
2. **Bottleneck:**
   Har element ki count alag se ginne mein kaam
   repeat ho raha tha, aur frequency map use karne
   par `O(N)` extra memory lagti thi.
3. **Optimization:**
   Pairwise cancellation (`count` increment/decrement)
   se potential `candidate` ek pass mein mil jata
   hai aur `O(N)` extra space hat kar `O(1)` ho jata
   hai.

---