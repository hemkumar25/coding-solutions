class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i = 0;
        int j = 1;
         
         while(i<nums.length){
            if(j == nums.length){
                i++;
                j = i+1;
            }
            else if(nums[i]+ nums[j]== target){
                return new int[]{i,j};
            }else{
                j++;
            }

         }

         return new int[]{};
    }
}