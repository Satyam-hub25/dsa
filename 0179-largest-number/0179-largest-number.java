class Solution {
    public String largestNumber(int[] nums) {
        int n=nums.length;
        int max=0;
     String ans[]=new String[n];
       StringBuilder aans=new StringBuilder();
       for(int i=0;  i<nums.length; i++){
        ans[i]=String.valueOf(nums[i]);
       }
       // (b+a).compareto(a+b) means if 102(a+b) <210(b+a) so always return max firs as sorted formate;;
       Arrays.sort(ans,(a,b)->
       (b+a).compareTo(a+b));
       //aapendinig all in stringbuider
       for(int i=0; i<ans.length; i++){
        aans.append(ans[i]);
       }
       //stringbuilder sorting alwys gives largest combining elemnt first;
       if(aans.charAt(0)=='0') return "0";
       return aans.toString();
    }
}