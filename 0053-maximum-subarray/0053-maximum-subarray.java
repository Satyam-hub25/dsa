class Solution {
    public int maxSubArray(int[] nums) {
      int maximum=nums[0];
      int sum=0;
      for(int num : nums){
           if(sum<0)
            sum=0;
            sum+=num;
            maximum=Math.max(maximum,sum);
           }
           return maximum;
    }
}