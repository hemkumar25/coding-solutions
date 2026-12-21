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