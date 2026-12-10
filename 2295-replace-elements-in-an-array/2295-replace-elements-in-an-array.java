class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
       int row=operations.length;
       HashMap<Integer,Integer> map=new HashMap<>();
       for(int i=0; i<nums.length; i++){
        map.put(nums[i],i);
      }
           for(int i=0; i<row; i++){
      int a=operations[i][0];
      int b=operations[i][1];
      int idx=map.get(a);
      map.remove(a);
      map.put(b,idx);
    }
    for(int i=0; i<nums.length; i++){
        nums[i]=0;
    }
      for(int x : map.keySet()){
        nums[map.get(x)]=x;
      }
      return nums;
    }
}