# Reverse Words

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s**, reverse the string without reversing its individual words. Words are separated by dots(.).

- The string may contain leading or trailing dots(.) or multiple dots(.) between two words.
- The returned string should only have a single dot(.) separating the words and no extra dots should be included.

 **Examples :** 

```
Input: s = "i.like.this.program.very.much"
Output: "much.very.program.this.like.i"
Explanation: The words in the input string are reversed while maintaining the dots as separators, resulting in "much.very.program.this.like.i".
``` ```
Input: s = "..geeks..for.geeks."
Output: "geeks.for.geeks"
Explanation: After removing extra dots and reversing the whole string, the input string becomes "geeks.for.geeks".
``` ```
Input: s = "..home....."
Output: "home"
Explanation: The input string contains only one word with extra dots around it. After removing the extra dots, the output is "home".
```

## Solution

**Language:** Java  
**Runtime:** 0.17 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T07:30:26.962Z  

```java
class Solution {
    public String reverseWords(String s) {
        char[] arr = s.toCharArray();

        reverse(arr, 0, arr.length - 1);

        int start = 0;

        for (int i = 0; i <= arr.length; i++) {
            if (i == arr.length || arr[i] == '.') {

                reverse(arr, start, i - 1);
                start = i + 1;
            }
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '.' && (ans.length() == 0 ||
                ans.charAt(ans.length() - 1) == '.')) {
                continue;
            }
            ans.append(arr[i]);
        }
        
        if (ans.length() > 0 && ans.charAt(ans.length() - 1) == '.') {
            ans.deleteCharAt(ans.length() - 1);
        }

        return ans.toString();
    }

    private void reverse(char[] arr, int start, int end) {
        while (start < end) {
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reverse-words-in-a-given-string5459/1)