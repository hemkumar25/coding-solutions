# Longest Common Prefix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string `""`.

 

Original
Java
 **Example 1:** 

```
Input: strs = ["flower","flow","flight"]
Output: "fl"

```

 **Example 2:** 

```
Input: strs = ["dog","racecar","car"]
Output: ""
Explanation: There is no common prefix among the input strings.

```

 

 **Constraints:** 

- `1 <= strs.length <= 200`
- `0 <= strs[i].length <= 200`
- `strs[i]` consists of only lowercase English letters if it is non-empty.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 61.20%)  
**Memory:** 43 MB (beats 16.96%)  
**Submitted:** 2026-12-21T14:56:19.519Z  

```java
class Solution {
    public String longestCommonPrefix(String[] strs) {
            Arrays.sort(strs);
            int n = strs.length -1;

            StringBuilder ans = new StringBuilder();

            for(int i= 0; i<strs[0].length();i++){
               char c1 = strs[0].charAt(i);
               char c2 = strs[n].charAt(i);

               if(c1==c2){
                    ans.append(c1);
               }else{
                break;
               }
            }
       return new String(ans);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-common-prefix/)