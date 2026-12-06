## Spirally Traversing a Matrix

- **Trigger (Pehchan):**
  2D matrix ke elements ko outer layer se andar ki
  taraf spiral order (right -> down -> left -> up)
  mein traverse karna ho -> **Four-Boundary Shrinking
  Pointers** (charon kinaron ko andar sarkaate hue
  layer-by-layer elements collect karna).

- **Variables:**
  - `ans`: spiral order mein traverse kiye gaye
    elements ki list.
  - `firstRow`: abhi traverse hone wali sabse upar
    ki row boundary.
  - `lastRow`: abhi traverse hone wali sabse neeche
    ki row boundary.
  - `firstColmn`: abhi traverse hone wali sabse
    baayein (left) ki column boundary.
  - `lastColmn`: abhi traverse hone wali sabse
    daayein (right) ki column boundary.
  - `tne`: matrix ke total elements ki ginti,
    jisse saare elements collect hote hi extra
    steps roke ja sakein.
  - `i`: row direction mein move karne wala pointer.
  - `j`: column direction mein move karne wala
    pointer.

- **Core Logic:**
  - Matrix ko chaar boundaries (`firstRow`, `lastRow`,
    `firstColmn`, `lastColmn`) ke andar band maankar
    har loop mein ek kinara traverse karte hain:
    pehle top row mein left se right, phir right
    column mein upar se neeche, phir bottom row mein
    right se left, aur aakhir mein left column mein
    neeche se upar.
- Har kinara poora hote hi us taraf ki boundary ko
    andar ki taraf sikod (`++` ya `--`) dete hain
    taaki wo line dobara na aaye, aur jaise hi
    `ans` mein `tne` elements poore ho jaayein toh
    beech mein hi ruk jaate hain.
- Jab saari boundaries aapas mein cross kar jaayein
    ya sab elements mil jaayein, toh spiral order
    wali `ans` list return kar dete hain.

- **Edge Cases:**
  - Single-row (`1 x n`) ya single-column (`m x 1`)
    matrix -> pehle ya doosre step mein hi `tne`
    elements poore ho jaayenge aur break condition
    se duplicate traversal ruk jaayega.
  - Non-square matrix (jaise `2 x 3` ya `3 x 4`) ->
    `tne` check aur boundary shrinking se andar
    ki aadhi-adhoori layer par extra elements add
    nahi honge.
  - `1x1` matrix -> ek hi element `ans` mein jaakar
    turant return hoga.

- **Complexity:**
  Time: `O(m * n)` (matrix ke har cell ko sirf ek
  baar visit kiya jaata hai) | Space: `O(1)` (output
  list ke alawa auxiliary variables constant hain)

### The "Why" Check
1. **Brute Force:**
   Ek `visited` boolean matrix banakar direction
   array (`right`, `down`, `left`, `up`) ke saath
   tab tak chalna jab tak boundary ya visited cell
   na aa jaaye (`O(m * n)` time aur `O(m * n)`
   space).
2. **Bottleneck:**
   `visited` array rakhne se extra `O(m * n)` memory
   lagti thi, aur direction turn karne par har cell
   par boundary/visited checks badhte the.
3. **Optimization:**
   Chaar active boundaries (`firstRow`, `lastRow`,
   `firstColmn`, `lastColmn`) ko andar shift karne
   aur `tne` se rokne par `visited` array ki
   zaroorat khatam ho jaati hai, jisse auxiliary
   space `O(1)` ho jaati hai.

---