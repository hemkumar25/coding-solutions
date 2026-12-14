# Contains Duplicate

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums`, return `true` if any value appears  **at least twice**  in the array, and return `false` if every element is distinct.

 

Original
Java
 **Example 1:** 

 **Input:**  nums = [1,2,3,1]

 **Output:**  true

 **Explanation:** 

The element 1 occurs at the indices 0 and 3.

 **Example 2:** 

 **Input:**  nums = [1,2,3,4]

 **Output:**  false

 **Explanation:** 

All elements are distinct.

 **Example 3:** 

 **Input:**  nums = [1,1,1,3,3,4,3,2,4,2]

 **Output:**  true

 

 **Constraints:** 

- 1 <= nums.length <= 105
- -109 <= nums[i] <= 109

## Solution

**Language:** Java  
**Runtime:** 19 ms (beats 56.59%)  
**Memory:** 107.8 MB (beats 33.76%)  
**Submitted:** 2026-12-14T09:13:30.084Z  

```java
class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet <Integer> map = new HashSet<>();

        for(int i=0; i<nums.length; i++){
            int num = nums[i];
            if(map.contains(num)){
                return true;
            }
            map.add(num);
        }
        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/contains-duplicate/)