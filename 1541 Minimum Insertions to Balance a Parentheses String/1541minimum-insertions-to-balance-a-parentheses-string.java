class Solution {
    public int minInsertions(String s) {
        int left=0;
        int right=0;
        // Stack<Character> st = new Stack<>();

        for(int i=0; i<s.length(); i++){
            Character c = s.charAt(i);

            if(c=='('){
                // st.push(c);
                left++;
            }
            else{
                if(i!=s.length()-1 && s.charAt(i+1)==')'){
                    i++;
                    // if(!st.empty()){
                    //     st.pop();
                    // }
                    // else{
                    //     left++;
                    // }
                }
                else{
                    right++;
                    // if(!st.empty()){
                    //     st.pop();
                    // }
                    // else{
                    //     left++;
                    // }
                }
                if(left>0){
                    left--;
                }
                else{
                    right++;
                }
            }

            
        }

        // while(!st.empty()){
        //     right+=2;
        //     st.pop();
        // }

        right+=2*left;

        return right;
    }
}