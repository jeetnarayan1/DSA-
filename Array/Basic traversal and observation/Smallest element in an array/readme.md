Trigger (Pehchan): Unsorted array mein sabse chhota element chahiye → Single Pass / Linear Scan.

Core Logic:
      Pehle element (arr[0]) ko smallest maan lein.
      Index 1 se end tak loop chalayein; agar koi element smallest se chhota mile toh smallest ko update kar dein.

Edge Cases: Array mein sirf 1 element ho; saare elements positive hon (isliye smallest = 0 nahi, arr[0] ya Integer.MAX_VALUE se start karein); saare elements same hon.

Complexity: Time: O(N), Space: O(1).

  The "Why" Check:

Brute Force: Array ko sort kar dein (Arrays.sort(arr)) aur arr[0] return kar dein (O(NlogN)).

Bottleneck: Sirf ek minimum element dhoondhne ke liye baaki saare elements ko sort karna extra work tha.

Optimization: Ek smallest variable maintain karke sorting hata di aur single traversal mein  O(N) mein answer nikaal liya.

Quick Code Note:

Yahan bhi if (n == 1) return arr[0]; ki zaroorat nahi hai—n == 1 par loop run hi nahi hoga.

Agar ye question Sorted & Rotated Array ka hai (kyunki findMin(int[] arr) aksar usi ka signature hota hai), toh interview mein iska expected optimal approach Binary Search (O(logN)) hoga.
