# Rotate String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `goal`, return `true` *if and only if* `s` *can become* `goal` *after some number of **shifts** on* `s`.

A **shift** on `s` consists of moving the leftmost character of `s` to the rightmost position.

- For example, if `s = "abcde"`, then it will be `"bcdea"` after one shift.

 

Original
Java
 **Example 1:** 

 **Input:** s = "abcde", goal = "cdeab"

 **Output:** true

 **Explanation:** 

Rotating `s` to the left by 2 positions moves `"ab"` to the end, resulting in `"cdeab"`, which is equal to `goal`.

 **Example 2:** 

 **Input:** s = "abcde", goal = "abced"

 **Output:** false

 **Explanation:** 

No sequence of rotations of `s` can produce `"abced"`. The characters appear in a different relative order, so `goal` is not a rotation of `s`.

 

 **Constraints:** 

- `1 <= s.length, goal.length <= 100`
- `s` and `goal` consist of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 90.13%)  
**Memory:** 43.2 MB (beats 10.05%)  
**Submitted:** 2026-12-18T15:45:15.498Z  

```java
class Solution {
    public boolean rotateString(String s, String goal) {
       if (s.length() != goal.length()) {
            return false;
        }
 
        // Two empty strings already match.
        if (s.isEmpty()) {
            return true;
        }
 
        int n = s.length();
 
        // Try every possible starting position.
        for (int shift = 0; shift < n; shift++) {
            // Move the part before the cut to the end.
            String rotated =
                s.substring(shift) + s.substring(0, shift);
 
            if (rotated.equals(goal)) {
                return true;
            }
        }
 
        // No rotation matched the target.
        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/rotate-string/)