class Solution {
    public int maxSubArray(int[] nums) {
        int max_sum=nums[0];
        int curr_sum=nums[0];

        for( int i=1;i<nums.length;i++){
            curr_sum=Math.max(nums[i],curr_sum+nums[i]);
            max_sum=Math.max(curr_sum,max_sum);
        }

        return max_sum;

        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna