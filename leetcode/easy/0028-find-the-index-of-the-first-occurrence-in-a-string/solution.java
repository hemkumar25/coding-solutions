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