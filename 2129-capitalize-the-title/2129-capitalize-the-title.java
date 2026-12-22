class Solution {
    public String capitalizeTitle(String title) {
        String []s=title.toLowerCase().split("\\s+");
        for(int i=0; i<s.length; i++){
            //
            if(s[i].length()>2){
                //capitalize to c,a,p ----so we can excess first index of this stirng
                char []ch=s[i].toCharArray();
                //first index ko capital krdi
                ch[0]=Character.toUpperCase(ch[0]);
                //uske baad  ya string hua to use same index pe replace krdiya naye wale se Capitalize krke
                s[i]=new String(ch);
            }
        }
        
        return String.join(" ",s);
    }
}