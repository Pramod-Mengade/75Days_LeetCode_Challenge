class Solution {
    public int maxSubArray(int[] nums) {
        int currSum = nums[0];
        int maxSum = nums[0];

        for(int i = 1 ; i < nums.length ; i++){
             currSum = Math.max(currSum + nums[i], nums[i]);

            if(maxSum < currSum){
                maxSum = currSum;
            }
        }
        return maxSum;
    }
}