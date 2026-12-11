## Group Anagrams (Sorted-String Canonical Key + HashMap Grouping)

- **Trigger (Pehchan):**
  Strings ke array mein aise strings ko ek saath
  group karna ho jo ek-dusre ke anagrams hon
  (same characters, same counts, sirf order alag)
  -> **Canonical Sorted-String Key + HashMap**
  (har string `s` ke characters ko sort karke
  `key` banana, us `key` ke under `s` ko `map`
  mein group karna, aur phir saare groups ko `ans`
  mein collect karna).

- **Variables:**
  - `ans`: final `ArrayList<ArrayList<String>>`
    jisme anagram groups store hote hain.
  - `map`: `HashMap<String, ArrayList<String>>`
    jahan `key` sorted character string hoti hai
    aur value us anagram group ki `ArrayList<String>`
    hoti hai.
  - `s`: `arr` ke `for-each` loop mein current
    input string.
  - `chars`: `s.toCharArray()` se bana character
    array jise `Arrays.sort(chars)` se sort kiya
    jaata hai.
  - `key`: sorted `chars` se bana canonical
    `String` identifier (`new String(chars)`).
  - `st`: `map.keySet()` par loop chalate waqt
    current group key.

- **Core Logic:**
  - `arr` ki har string `s` ke liye `char[] chars = s.toCharArray()`
    banate hain aur `Arrays.sort(chars)` se uske
    characters ko ascending order mein sort karte
    hain—isliye saare anagrams ka `String key = new String(chars)`
    bilkul same banta hai.
  - Agar `map` mein `!map.containsKey(key)` ho,
    toh `map.put(key, new ArrayList<>())` se naya
    group list banate hain, aur phir `map.get(key).add(s)`
    se original string `s` ko us group mein add
    kar dete hain.
  - Saari strings process hone ke baad `map.keySet()`
    ke har `st` par loop chala kar `ans.add(map.get(st))`
    karte hain aur `ans` return kar dete hain.

- **Edge Cases:**
  - Empty strings (`""`) ya single-character strings
    -> `""` ka `key` `""` banega aur same group
    mein aa jaayega; single char khud ka key hoga.
  - Empty input array (`arr.length == 0`) ->
    loops nahi chalenge aur khali `ans` return
    hoga.
  - Koi anagram na ho -> har distinct string ya
    uske sorted form ke hisaab se alag-alag group
    banenge.

- **Time & Space Complexity:**
  Time: `O(N * K log K)` (jahan `N` strings ki
  sankhya hai aur `K` maximum string length hai—
  har string ke `chars` ko sort karne mein `O(K log K)`
  lagta hai) | Space: `O(N * K)` (`map`, `chars`
  array, aur `ans` mein strings/keys store karne
  ke liye).

### The "Why" Check
1. **Brute Force:**
   Har string `arr[i]` ke liye baaki strings
   `arr[j]` (`j > i`) ko compare/frequency-check
   karke anagram pairs dhoondhna aur already
   grouped strings ko track karna (`O(N^2 * K)`).
2. **Bottleneck:**
   Har pair ko baar-baar compare karne se `O(N^2)`
   strings comparisons hote the, aur visited
   strings ka track rakhna extra overhead banata
   tha.
3. **Optimization:**
   Har string ko sort karke ek canonical `key`
   banane se saare anagrams ek hi `HashMap` bucket
   mein `O(1)` average lookup se seedha group ho
   jaate hain, jisse time `O(N * K log K)` ho jaata
   hai.

---



## Group Anagrams (Character-Count Signature Key + HashMap Grouping)

- **Trigger (Pehchan):**
  Strings ke array mein anagrams ko group karna
  ho aur har string ko sort (`O(K log K)`) karne
  ke bajaye `'a'-'z'` character frequencies se
  direct `O(K)` signature key banani ho ->
  **26-Char Frequency Signature + HashMap**
  (har string `s` ke liye length-`26` count array
  bharkar `new String(count)` se `key` banana,
  same `key` wale strings ko `map` ke `List`
  mein group karna, aur `map.values()` return
  karna).

- **Variables:**
  - `map`: `Map<String, List<String>>` jahan `key`
    `26`-length frequency signature string hoti
    hai aur value us anagram group ki `List<String>`
    hoti hai.
  - `s`: `strs` ke `for-each` loop mein current
    input string.
  - `count`: `new char[26]` array jo current
    string `s` ke lowercase letters `'a'` se `'z'`
    (`s.charAt(i) - 'a'`) ki frequency count
    store karta hai.
  - `i`: `0` se `s.length() - 1` tak string `s`
    ke characters scan karne wala loop index.
  - `key`: `new String(count)` se bana `26`-character
    signature string jo anagram grouping ke liye
    key ka kaam karta hai.

- **Core Logic:**
  - `strs` ki har string `s` ke liye `char[] count = new char[26]`
    banate hain (default values `'\0'`).
  - `i = 0` se `s.length() - 1` tak har character ke
    liye `count[s.charAt(i) - 'a']++` se us letter
    ki frequency badhate hain.
  - `String key = new String(count)` se `26`-char
    key banate hain; agar `!map.containsKey(key)` ho
    toh `map.put(key, new ArrayList<>())` banate
    hain aur `map.get(key).add(s)` se `s` ko us
    group mein add karte hain.
  - Saare strings process hone ke baad `new ArrayList<>(map.values())`
    se sabhi grouped lists return kar dete hain
    (note: agar kisi letter ki count `256` se
    zyada ho toh `char` wrap-around ho sakta hai,
    isliye bade strings mein `StringBuilder` +
    delimiter jaise `#` zyada safe rehta hai).

- **Edge Cases:**
  - Empty string `""` -> `count` mein saare `0`
    (`'\0'`) rahenge, `key` banega, aur saare `""`
    ek hi group mein aa jaayenge.
  - Empty input array (`strs.length == 0`) ->
    loop nahi chalega aur khali list return hogi.
  - Lowercase `'a'-'z'` ke alaawa uppercase ya
    non-letter characters hon -> `s.charAt(i) - 'a'`
    out-of-bounds index de sakta hai, isliye ye
    approach lowercase `'a'-'z'` strings ke liye
    hoti hai.

- **Time & Space Complexity:**
  Time: `O(N * K)` (`N` strings hain, har string
  ka `O(K)` scan + fixed `26` length key creation
  aur `O(1)` average `HashMap` operations; sorting
  ka `log K` factor hat gaya) | Space: `O(N * K)`
  (`map` mein `N` strings of length `K` + `26`-char
  keys + output list ke liye).

### The "Why" Check
1. **Brute Force:**
   Har string `strs[i]` ke liye baaki strings
   `strs[j]` (`j > i`) se character-by-character
   anagram check karke groups banana (`O(N^2 * K)`).
2. **Bottleneck:**
   Har string ko sort karne par `O(K log K)` time
   lagta tha, aur pairwise comparison mein `O(N^2)`
   strings check hoti thin.
3. **Optimization:**
   Length-`26` frequency array se har string ki
   signature `O(K)` mein ban jaati hai (`log K`
   sorting hat jaata hai), jisse overall time
   `O(N * K)` ho jaata hai.

---

## Group Anagrams (Delimiter-Separated `#` Frequency Key + HashMap Grouping)

- **Trigger (Pehchan):**
  Strings ke array mein anagrams ko group karna
  ho aur `char[26]` wrap-around (`> 256` count)
  ya ambiguous counts se bachne ke liye explicit
  `#` delimiter ke saath frequency signature
  key banani ho -> **Delimited `#` Frequency Key +
  HashMap** (har string `s` ke liye `26` letters
  ki count nikaal kar `#c0#c1...#c25` jaisa `key`
  banana aur same `key` wale strings ko `map`
  mein group karna).

- **Variables:**
  - `map`: `Map<String, List<String>>` jahan `key`
    `#`-delimited frequency string hoti hai aur
    value us anagram group ki `List<String>` hoti
    hai.
  - `s`: `strs` ke `for-each` loop mein current
    input string.
  - `freq`: length-`26` integer array (`int[26]`)
    jo current string `s` mein `'a'` se `'z'`
    (`s.charAt(i) - 'a'`) tak har letter ki exact
    count store karta hai.
  - `sb`: `StringBuilder` jo `26` counts ko `#`
    separator ke saath jodkar unique `key` banata
    hai.
  - `i`: `0` se `s.length() - 1` tak string `s`
    ke characters scan karne wala loop index.
  - `key`: `sb.toString()` se bani canonical key
    (e.g., `"eat"` aur `"tea"` dono ke liye
    `#1#0#0#0#1...#1...#0`).

- **Core Logic:**
  - Har string `s` ke liye `int[] freq = new int[26]`
    banate hain aur `0` se `s.length() - 1` tak
    `freq[s.charAt(i) - 'a']++` se har character
    ki exact count gin-te hain.
  - `StringBuilder sb = new StringBuilder()` mein
    `0` se `25` tak har index ke liye `sb.append('#').append(freq[j])`
    karte hain—`#` lagane se count `11` aur `1, 1`
    jaise cases mein collision/ambiguity nahi
    hoti.
  - `String key = sb.toString()` se `map` mein
    check/insert karke `map.computeIfAbsent(key, k -> new ArrayList<>()).add(s)`
    (ya `containsKey` + `put` + `add`) se `s` ko
    group karte hain, aur aakhir mein `new ArrayList<>(map.values())`
    return kar dete hain.

- **Edge Cases:**
  - Kisi character ki frequency `> 256` ya multi-digit
    ho -> `int[26]` aur `#` delimiter hone se
    overflow ya digit-merge (`12` vs `1`+`2`)
    nahi hota.
  - Empty string `""` -> sab `freq[j]` `0` rahenge
    aur `key` `#0#0...#0` banega, jisse saare `""`
    ek group mein aa jaayenge.
  - Lowercase `'a'-'z'` ke alaawa characters hon
    -> `s.charAt(i) - 'a'` out-of-bounds ho
    sakta hai, isliye ye lowercase `'a'-'z'`
    strings ke liye designed hai.

- **Time & Space Complexity:**
  Time: `O(N * K)` (`N` strings, har string ka
  `O(K)` frequency scan + fixed `26` steps ka
  `sb` build aur `O(1)` average `HashMap` lookup/
  insert) | Space: `O(N * K)` (`map` mein `N`
  strings of length `K` + `key` strings + output
  list ke liye).

### The "Why" Check
1. **Brute Force:**
   Har string ke liye baaki strings se character
   frequency compare karke groups banana
   (`O(N^2 * K)`).
2. **Bottleneck:**
   Sorting mein `O(K log K)` lagta hai, aur raw
   `new char[26]` key mein badi counts par `char`
   wrap-around ya delimiter-less collision ka risk
   rehta hai.
3. **Optimization:**
   `int[26]` count aur `#` delimiter se `O(K)`
   mein unambiguous signature `key` banti hai,
   jisse time `O(N * K)` rehta hai aur high-count
   collisions bhi ruk jaate hain.

---