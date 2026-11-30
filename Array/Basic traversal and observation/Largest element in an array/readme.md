Trigger (Pehchan): Unsorted array mein single max/min value chahiye (no sorting allowed/needed) → Single Pass / Linear Scan.

Core Logic:
      Pehle element (arr[0]) ko largest maan lein.
      Index 1 se end tak loop chalayein; agar koi element largest se bada mile toh largest ko update kar dein.

Edge Cases: Array mein sirf 1 element ho; saare elements negative hon (isliye largest = 0 nahi, arr[0] ya Integer.MIN_VALUE se start karein); saare elements same hon.

Complexity: Time: O(N), Space: O(1).

Brute Force: Poore array ko sort kar dein (Arrays.sort(arr)) aur last element (arr[n-1]) return kar dein
O(NlogN)).

Bottleneck: Sirf ek max element dhoondhne ke liye baaki saare elements ko order mein lagane ka extra kaam ho raha tha.

Optimization: Ek variable (largest) maintain karke humne sorting hata di aur sirf ek traversal mein  O(N) mein answer nikaal liya.

Quick Code Note: if(n == 1) return arr[0]; likhne ki zaroorat nahi hai—agar n == 1 hoga, toh for loop (i = 1; i < 1) chalega hi nahi aur seedha arr[0] return ho jayega.
