class Solution {
    public int[] productExceptSelf(int[] nums) {

        int ans[] = new int[nums.length];
        Arrays.fill(ans,1);

        int pre=1;
        int post=1;

        for( int i=0;i<nums.length;i++){
            ans[i]=pre;
            pre=nums[i]*pre;
        }

        for( int j=nums.length-1;j>=0;j--){
            ans[j]=ans[j]*post;
            post=nums[j]*post;
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna