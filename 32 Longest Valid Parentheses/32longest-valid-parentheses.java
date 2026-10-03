// class Solution {
//     public int longestValidParentheses(String s) {
//         int len = s.length();
//         char arr[] = new char[len];
//         int top = -1;

//         int max=0;
//         int curr=0;

//         for(int i=0;i<len;i++){
//             char c = s.charAt(i);
//             if(c=='('){
//                 arr[++top] = '(';
//             }
//             else{
//                 if(top==-1){
//                     curr=0;
//                 }
//                 else if(c==')' && arr[top]=='('){
//                     top--;
//                     curr+=2;
//                 }
//                 else{
//                     curr=0;
//                 }
//             }
//             if(curr>max){
//                 max=curr;
//             }
//         }

//         return max;
//     }
// }


class Solution {
    public int longestValidParentheses(String s) {
        int[] stack = new int[s.length() + 1];

        int top = 0;
        stack[0] = -1;

        int max = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                stack[++top] = i;
            } 
            else {
                top--;

                if (top == -1) {
                    stack[++top] = i;
                } 
                else {
                    max = Math.max(max, i - stack[top]);
                }
            }
        }

        return max;
    }
}