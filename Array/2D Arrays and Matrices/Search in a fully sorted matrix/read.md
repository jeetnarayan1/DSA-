## Search in a Sorted Matrix (2D Binary Search)

- **Trigger (Pehchan):**
  Aisi 2D matrix mein target element dhundhna ho jo
  globally sorted ho (har row sorted ho aur har agla
  row pichhle row ke aakhiri element se bada ho) ->
  **Binary Search on Virtual 1D Index** (`0` se
  total cells minus one tak index mapping).

- **Variables:**
  - `low`: virtual 1D sorted search space ka starting
    index (`0`).
  - `high`: virtual 1D sorted search space ka ending
    index.
  - `mid`: `low` aur `high` ke beech ka middle virtual
    index.
  - `row`: `mid` virtual index ko matrix ki actual
    row mein map karne ke liye row number.
  - `col`: `mid` virtual index ko matrix ke actual
    column mein map karne ke liye column number.

- **Core Logic:**
  - Poori matrix ko bina extra 1D array banaye ek
    sorted sequence maankar `low` aur `high` ke beech
    binary search chalate hain.
- Har `mid` ko `row` aur `col` coordinates mein
    convert karke actual cell check karte hain: target
    milne par `true`, chhota hone par `low` aage
    badhate hain, aur bada hone par `high` peeche
    laate hain.
- Agar `low > high` ho jaye toh target matrix mein
    maujood nahi hai aur `false` return karte hain.

- **Edge Cases:**
  - Target sabse chhote ya sabse bade element se bahar
    ho -> search space khatam hokar `false` return
    hoga.
  - `low + high` bada hone par integer overflow ka
    risk -> bade indices ke liye midpoint safely
    calculate karna zaroori hota hai.
  - Matrix `1x1` ho -> single check mein `true` ya
    `false` mil jayega.

- **Complexity:**
  Time: `O(log(m * n))` (har step mein bacha search
  space aadha hota hai) | Space: `O(1)` (sirf index
  aur pointer variables use hue hain)

### The "Why" Check
1. **Brute Force:**
   Poore 2D matrix ke har cell ko linear scan karke
   target dhundhna (`O(m * n)`).
2. **Bottleneck:**
   Matrix ke globally sorted order ka use na karne
   se har comparison mein sirf ek hi element hat raha
   tha, jisse kaafi extra checks lag rahe tha.
3. **Optimization:**
   Virtual 1D index ko `row` aur `col` mein map karke
   binary search lagane se har step mein aadha search
   space hat jata hai aur time `O(log(m * n))` ho
   jata hai.

---