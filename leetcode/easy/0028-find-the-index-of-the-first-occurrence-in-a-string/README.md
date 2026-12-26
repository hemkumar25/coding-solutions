# Find the Index of the First Occurrence in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `needle` and `haystack`, return the index of the first occurrence of `needle` in `haystack`, or `-1` if `needle` is not part of `haystack`.

 

Original
Java
 **Example 1:** 

```
Input: haystack = "sadbutsad", needle = "sad"
Output: 0
Explanation: "sad" occurs at index 0 and 6.
The first occurrence is at index 0, so we return 0.

```

 **Example 2:** 

```
Input: haystack = "leetcode", needle = "leeto"
Output: -1
Explanation: "leeto" did not occur in "leetcode", so we return -1.

```

 

 **Constraints:** 

- `1 <= haystack.length, needle.length <= 104`
- `haystack` and `needle` consist of only lowercase English characters.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 63.82%)  
**Memory:** 42.6 MB (beats 51.24%)  
**Submitted:** 2026-12-26T09:59:04.465Z  

```java
class Solution {
    public int strStr(String haystack, String needle) {
        ArrayList <Integer> result = new ArrayList<>();

        int m = haystack.length();
        int n = needle.length();

        if(n>m){
            return -1;
        }
        if(n==0) return 0;

        for(int i=0; i<=m-n; i++){
            int matched = 0;

            while(matched<n && haystack.charAt(i+matched) == needle.charAt(matched)){
                matched++;
            }

            if(matched == n){
                return i;
            }
        }
        return -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/)