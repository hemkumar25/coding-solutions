# Check Consonants and Vowels

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a string **s,** containing only lowercase letters. Count the number of vowels and the number of consonants.

- If vowel count > consonant return 1.
- If vowel count < consonant return -1.
- If vowel count = consonant return 0.

 **Examples:** 

```
Input: s = thequickbrownfoxjumpsoverthelazydog
Output: -1
Explanation: The string contains 11 vowels and 24 consonants. Since the number of consonants is greater than the number of vowels, the output is -1
``` ```
Input: s = aaaaaa
Output: 1
Explanation: The string contains 6 vowels and 0 consonants. Since the number of consonants is lesser than the number of vowels, the output is 1
``` ```
Input: s = abab
Output: 0
Explanation: The string contains 2 vowels and 2 consonants. Since the number of consonants is same as than the number of vowels, the output is 0
```

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T06:18:48.649Z  

```java
import java.util.*;
class Solution {
    public int checkString(String str) {
        // Your code goes here
        int[] count = new int[2];
        String vow = "aeiouAEIOU";


        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(vow.contains(String.valueOf(ch))){
                count[0]++;
            }else{
                count[1]++;
            }
        }
        
        if(count[0]>count[1]){
            return 1;
        }else if(count[0]<count[1]){
            return -1;
        }else{
            return 0;
        }
    }
}
// class Main {
//     public static void main(String[] args) {
//       String str =  "Take u forward is Awesome";

//         Solution sol = new Solution();

//         int [] ans = sol.countVowelsConsonantsSpaces(str);

//         System.out.println(Arrays.toString(ans));

//     }
// }
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/consonants-and-vowels-check-java/1)