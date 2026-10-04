class Solution {
    public boolean checkValidString(String s) {
        Stack<Integer> st = new Stack<>();
        // int star = 0;
        // use another stack for storing star indices
        // and we would only store the indices since position matters
        Stack<Integer> star = new Stack<>();

        for(int i=0; i<s.length(); i++){
            Character c = s.charAt(i);

            if(c=='('){
                st.push(i);
            }
            else if(c=='*'){
                star.push(i);
            }
            else{
                if(c==')'){
                    if(!st.isEmpty()){
                        st.pop();
                    }
                    else if(!star.isEmpty()){
                        star.pop();
                    }
                    else{
                        return false;
                    }
                }
            }
        }

        // if(!st.isEmpty()){
        //     return false;
        // }

        while(!st.empty() && !star.empty()){
            if(st.peek()<star.peek()){
                st.pop();
                star.pop();
            }
            else{
                return false;
            }
        }

        return st.empty();
    }
}