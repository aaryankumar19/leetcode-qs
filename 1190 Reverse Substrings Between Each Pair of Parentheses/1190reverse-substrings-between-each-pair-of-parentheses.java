class Solution {
    public String reverseParentheses(String s) {
        Stack<String> st = new Stack<>();
        StringBuilder res = new StringBuilder();

        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c!=')'){
                st.push(String.valueOf(c));
            }
            else{
                StringBuilder sb = new StringBuilder();
                while(!st.empty() && !st.peek().equals("(")){
                    String reversed = new StringBuilder(st.pop()).reverse().toString();
                    sb.append(reversed);
                }
                st.pop();
                st.push(sb.toString());
            }
        }

        while(!st.empty()){
            res = res.insert(0,st.pop());
        }

        return res.toString();
    }
}