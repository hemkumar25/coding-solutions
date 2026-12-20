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