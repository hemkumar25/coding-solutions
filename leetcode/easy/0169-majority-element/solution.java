class Solution {
    public int majorityElement(int[] nums) {
        int freq = 0;
        int ans = 0;

        for(int i = 0; i<nums.length; i++){
            if(nums[i] == ans){
                freq++;
            }else if(freq == 0){
                ans = nums[i];
            }else{
                freq--;
            }
        }
        return ans;
    }
}
