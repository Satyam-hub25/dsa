class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int J=0;
        int max=0;
        char[] ch=s.toCharArray();
        for(int i=0; i<ch.length; i++){
          while(set.contains(ch[i])){
             set.remove(ch[J]);
             J++;
          }
          set.add(ch[i]);
          max=Math.max(max,set.size());
        }
        return max;
    }
}