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