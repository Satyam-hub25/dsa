class Solution {
    public void sortColors(int[] nums) {
        TreeMap<Integer,Integer> map=new TreeMap<>();
         for(int i=0; i<nums.length; i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
         }
         int i=0;
         for(int x : map.keySet()){
            //freq of 0=2 jab tak freq ek ek   krke 0 mean count=0 nhi hojta tab tak phe array me 0 h store hoga then 1 then 2 then 3 hoga and so on...
            int count=map.get(x);
            while(count>0){
            nums[i++]=x;
            count--;
            }
         }
    }
}