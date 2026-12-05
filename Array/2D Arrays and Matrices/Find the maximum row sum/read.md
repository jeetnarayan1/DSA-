## Maximum Row Sum and Index in a Square Matrix

- **Trigger (Pehchan):**
  Square matrix ki har row ka sum nikal kar sabse
  bada row sum aur us row ka index return karna ho ->
  **Row-wise Accumulation + Running Maximum**
  (har row ke elements ka total nikal kar ab tak ke
  best sum se compare karna).

- **Variables:**
  - `idx`: sabse zyada sum wali row ka index (`-1` se
    start hota hai).
  - `maxSum`: ab tak mila sabse bada row sum.
  - `sum`: current row ke elements ka running total.
  - `res`: final result list jisme pehle best row ka
    index aur phir maximum sum store hota hai.

- **Core Logic:**
  - Har row ke liye `sum` ko zero karke us row ke
    saare elements ka total nikalte hain (dhyaan rahe
    ki method ka naam `colMaxSum` hone ke bawajood code
    asli mein row-wise sum nikal raha hai).
- Current row ka `sum` agar ab tak ke `maxSum` se
    zyada aaye, toh `maxSum` ko update karke `idx` mein
    us row ka index store kar lete hain.
- Sabhi rows check karne ke baad `idx` aur `maxSum`
    ko `res` mein daal kar return kar dete hain.

- **Edge Cases:**
  - Saare row sums negative hon -> `maxSum` sabse
    bade (least negative) sum ko pakad lega aur sahi
    row index `idx` return karega.
  - Do ya zyada rows ka sum barabar aur maximum ho ->
    strict comparison ki wajah se pehle aane wali row
    ka index `idx` mein bana rahega.
  - Matrix `1x1` ho -> single element hi `maxSum`
    banega aur index `0` ke saath return hoga.

- **Complexity:**
  Time: `O(N^2)` (square matrix ke sabhi `N * N`
  cells ek-ek baar sum hote hain) | Space: `O(1)`
  (output list ke alawa auxiliary variables constant
  hain)

### The "Why" Check
1. **Brute Force:**
   Har row ka sum alag-alag loops aur temporary
   array/list mein store karke baad mein ek aur pass
   se maximum dhundhna.
2. **Bottleneck:**
   Saare row sums ko pehle se store karne par extra
   memory lag sakti thi aur alag se scan karna padta
   tha.
3. **Optimization:**
   Har row ka `sum` nikalte hi turant `maxSum` aur
   `idx` update karne se alag storage ki zaroorat
   nahi padti aur ek hi double-loop traversal mein
   index aur maximum sum dono mil jaate hain.

---