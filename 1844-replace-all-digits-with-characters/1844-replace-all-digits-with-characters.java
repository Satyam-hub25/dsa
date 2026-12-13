class Solution {
    public String replaceDigits(String s) {
        String ans="";
        for(int i=0; i<s.length(); i++){
           if(Character.isDigit(s.charAt(i))){
    //at(i-1)='a'+at(i)='1'-'0'='1' so =>'a'+1=97(ascii for a)+1=98(for b)
         char ch=(char)(s.charAt(i-1)+s.charAt(i)-'0'); //b 1st change
         ans +=ch; //added b in index 1;
           }else{
            ans +=s.charAt(i);//if letter so directly added to string
           }
        }
        return ans;
    }
}