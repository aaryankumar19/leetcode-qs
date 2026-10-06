class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Character> st = new Stack<>();
        int extra = 0;

        for(int i=0;i<s.length();i++){
            Character c = s.charAt(i);
            if(c=='('){
                st.push(c);
            }
            else{
                if(!st.isEmpty() && st.peek()=='('){
                    st.pop();
                }
                else{
                    extra++;
                }
            }
        }

        return st.size()+extra;
    }
}