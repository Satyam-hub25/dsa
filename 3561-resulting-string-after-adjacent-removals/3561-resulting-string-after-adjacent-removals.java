class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(!st.isEmpty()){
            char a=st.peek();
            if( Math.abs(a-ch)==1 || ( a=='a' && ch=='z' )|| (a=='z'&& ch=='a')){
            st.pop();
            continue;
            }
        }
         st.push(ch);
        }
        StringBuilder ans=new StringBuilder();
       while(!st.isEmpty()){
        ans.append(st.pop());
       }
      
        return ans.reverse().toString();
    }
}