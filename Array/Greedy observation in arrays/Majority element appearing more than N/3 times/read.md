## Majority Element II (More Than N/3 Times)

- **Trigger (Pehchan):**
  Un elements ko dhundhna jinki frequency array size
  ke one-third se zyada ho -> **Extended Boyer-Moore
  Voting Algorithm** (max 2 elements hi possible hain).

- **Variables:**
  - `ans`: final majority elements ki list.
  - `ele1`, `ele2`: do potential majority candidates.
  - `cnt1`, `cnt2`: `ele1` aur `ele2` ka vote count /
    asli frequency.
  - `temp`: do answers ko sorted order mein swap karne
    ke liye temporary variable.

- **Core Logic:**
  - `ele1` aur `ele2` do contenders hain jinke votes
    `cnt1` aur `cnt2` sambhalte hain; match aane par
    unka vote badhta hai, khali slot (`0` vote) par
    naya candidate aata hai, aur teeno alag hone par
    `cnt1` aur `cnt2` ghata kar ek-doosre ko cancel
    karte hain.
  - Pehle pass se bache `ele1` aur `ele2` sirf
    possible candidates hote hain, isliye doosre pass
    mein `cnt1` aur `cnt2` ko reset karke unki asli
    ginti nikalte hain aur jo one-third se zyada hon
    unhe `ans` mein daal dete hain.

- **Edge Cases:**
  - Koi element one-third se zyada na ho -> empty list
    return hogi.
  - `ele1` aur `ele2` same value ban jayein -> duplicate
    add na ho isliye alag check rakhte hain.
  - Array empty ho -> non-empty input assumed.

- **Complexity:**
  Time: `O(N)` | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har element ki frequency poore array mein dobara
   ginna (`O(N^2)`), ya map mein counts store karna
   (`O(N)` space).
2. **Bottleneck:**
   Har element ki count alag se nikalne mein kaam
   repeat ho raha tha, ya map se extra space lag rahi
   thi.
3. **Optimization:**
   Teen distinct elements ko cancel karne ke logic se
   sirf 2 candidates track karne pade, jisse `O(N)`
   time aur `O(1)` extra space mein kaam ho gaya.

---