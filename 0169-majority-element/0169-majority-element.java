class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i : nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        int max=0;
        int ans=0;
        for(int val : map.keySet()){
            if(map.get(val)>max){
                max=map.get(val);
                ans=val;
            }
        }
        return ans;
    }
}