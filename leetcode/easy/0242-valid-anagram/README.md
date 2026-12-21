# Valid Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

 

Original
Java
 **Example 1:** 

 **Input:** s = "anagram", t = "nagaram"

 **Output:** true

 **Example 2:** 

 **Input:** s = "rat", t = "car"

 **Output:** false

 

 **Constraints:** 

- `1 <= s.length, t.length <= 5 * 104`
- `s` and `t` consist of lowercase English letters.

 

 **Follow up:** What if the inputs contain Unicode characters? How would you adapt your solution to such a case?

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 90.61%)  
**Memory:** 44 MB (beats 64.33%)  
**Submitted:** 2026-12-21T15:39:21.778Z  

```java
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        // char [] s1 = s.toCharArray();
        // char [] t1 = t.toCharArray();

        // Arrays.sort(s1);
        // Arrays.sort(t1);

        // return Arrays.equals(s1,t1);

        int [] freq = new int[26];

        for(int i = 0 ; i<s.length(); i++){
            freq[s.charAt(i) -  'a']++;
        } 
        for(int i = 0 ; i<t.length(); i++){
            freq[t.charAt(i) -  'a']--;
        } 

        for(int i=0; i<freq.length;i++){
            if(freq[i]!=0){
                return false;
            }
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-anagram/)