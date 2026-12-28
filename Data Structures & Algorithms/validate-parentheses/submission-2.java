class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack();
        if(st.size()==0 && (s.charAt(0)=='}' || s.charAt(0) == ')' || s.charAt(0)==']')) return false;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(st.size()==0 || ch=='{' || ch == '(' || ch=='['){
                st.push(ch);
            } else if( (st.peek()=='(' && ch!=')') ||
                       ( st.peek()=='{' && ch!='}') ||
                       ( st.peek()=='[' && ch!=']') 
                    ){
                        return false;
                    }
                    else{
                        if(st.size()>0) st.pop();
                        else return false;
                    }

        }
        return (st.size()==0);
    }
}
