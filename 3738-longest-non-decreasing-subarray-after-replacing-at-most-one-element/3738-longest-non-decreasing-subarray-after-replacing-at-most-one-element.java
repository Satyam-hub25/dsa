class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        //single elemnt bhi valid subarray hot hai to count=1;
        int count=1;
        //count =1 phle hi rahge t max =1 bhi hoga
        int max=1;
        //replace elemnt count;
        int nayaElement=1;
        //to store count
          int prev=0;
        for(int i=1; i<nums.length; i++){
            //possibly of replace (at least 1 your choice replacment so count+1 stored in max already)
            max=Math.max(max,count+1);
            //if 1 <=2
           if(nums[i-1]<=nums[i]){
            //order shi hai to replac dono badhao
            nayaElement++;
           }else {
            nayaElement=2;
           }
            //previous elemnt replace krke connect krdo
            if(i>=2 && nums[i-2]<=nums[i]){
          nayaElement =Math.max(nayaElement,prev+2);
           } 
           prev=count;
           if(nums[i-1]<=nums[i]){
            count++;
           }else{
           //condition fails so new subarray len counting start
           count=1;
           }
             max=Math.max(max,nayaElement);
        }
        return max;
    }
}