* **Core Logic:**
  * Outer loop `i` (`0` se `n - 1`) subarray ki shuruat
    fix karta hai aur `temp = 0` se current sum reset
    karta hai.
  * Inner loop `j` (`i` se `n - 1`) subarray ko aage
    badhata hai; har step par `temp += arr[j]` se naya
    subarray sum banta hai aur `result += temp` mein jud
    jata hai.
  * sum subarray between current starting 
  * and ending points


# Contribution Technique – Sum of All Subarrays

## 1. Core Idea
Har element kitne subarrays mein present hai, ye calculate karke uska total contribution nikalna.

## 2. Formula

Contribution = arr[i] * (i + 1) * (n - i)

Where:
- arr[i] = Current element ki value.
- n = Array ka total size.
- i + 1 = Possible starting positions (index 0 se i tak).
- n - i = Possible ending positions (index i se n-1 tak).

## 3. Multiply Kyun Karte Hain?

Starting aur ending positions independent choices hain.

Frequency = (i + 1) * (n - i)

Element ki total contribution:

Contribution = arr[i] * Frequency

## 4. Example

arr = [1, 2, 3]
n = 3

| Element | Frequency | Contribution |
|---------|-----------|--------------|
| 1 (i=0) | 1 * 3 = 3 | 1 * 3 = 3 |
| 2 (i=1) | 2 * 2 = 4 | 2 * 4 = 8 |
| 3 (i=2) | 3 * 1 = 3 | 3 * 3 = 9 |

Total Sum = 3 + 8 + 9 = 20


## 6. Complexity

- Time Complexity: O(n)
- Space Complexity: O(1)

## Remember

Element ki value * Us element ke total subarrays mein appearances
= Total Contribution.