## Count Subarrays With Exact K Odd Numbers (Nice Subarrays — Sliding Window + At-Most Trick)

- **Trigger (Pehchan):**
  Integer array (`arr`) mein aise contiguous subarrays ki count nikaalni ho jisme **exact `k` odd numbers** hon (jaise *Count Number of Nice Subarrays*) -> **AtMost(k) - AtMost(k - 1)** with variable-size sliding window (`i`, `j`) and parity (`arr[x] % 2`) as the running sum.

- **Variables:**
  - `i`, `j`: sliding window ke start aur end pointers (`currSum` window `[i .. j - 1]` ke odd counts ka sum rakhta hai).
  - `currSum`: current window mein odd numbers ki count (`arr[x] % 2` se `0` ya `1` add/subtract hota hai).
  - `noOfSum`: abhi tak milne wale valid (`oddCount <= k`) subarrays ki total count.

- **Core Logic:**
  - **Intuition:** Odd numbers ko `1` aur even numbers ko `0` maan lo (`arr[x] % 2`). Ab problem *exact `k` odd numbers* se badal kar *exact sum `k`* ban jaati hai, aur non-negative counts ke liye `exact(k) = atMost(k) - atMost(k - 1)`.
  - **Window Expansion (`number`):** Har `i` ke liye `j` ko tab tak aage badhate hain jab tak `currSum + (arr[j] % 2) <= k` rahe. Isse `j` us pehle index par rukta hai jahan `k` ki limit cross hoti hai.
  - **Counting Valid Subarrays:** Is fixed `i` se start hone wale aur `j` se pehle khatam hone wale saare subarrays (`i..i`, `i..i+1`, ..., `i..j-1`) valid hain—in ki count `j - i` hai, jo `noOfSum` mein judti hai.
  - **Slide & Guard:** Agle `i` ke liye `currSum -= (arr[i] % 2)` karke left element ka odd-contribution hata dete hain; agar `k < 0` ho toh `0` return hota hai.

- **Edge Cases:**
  - `k == 0` -> `atMost(0) - atMost(-1)` se sirf all-even subarrays count honge.
  - Array mein saare numbers even hon -> `currSum` hamesha `0` rahega; `k >= 1` par `atMost(k)` aur `atMost(k - 1)` dono `n*(n+1)/2` honge, so answer `0` aayega.
  - Negative numbers in `arr` -> Java mein `arr[x] % 2` negative odd ke liye `-1` de sakta hai; safe parity ke liye `(arr[x] & 1)` use karna behtar hai.

- **Time & Space Complexity:**
  Time: `O(N)` (`i` aur `j` dono `0..n-1` mein monotonically move karte hain) | Space: `O(1)`

### The "Why" Check
1. **Brute Force:**
   Har `(i, j)` subarray mein odd numbers ginna aur `== k` hone par count badhana (`O(N^2)` / `O(N^3)`).
2. **Bottleneck:**
   Har subarray ke liye odd count dobara nikalne se kaam repeat hota tha, aur exact `k` par window ko shrink/expand karne ki ek-sided monotonicity nahi milti.
3. **Optimization:**
   Parity ko `0/1` sum mein convert karke `atMost(k) - atMost(k - 1)` sliding window se `O(N)` time aur `O(1)` space mein exact count nikaal liya.