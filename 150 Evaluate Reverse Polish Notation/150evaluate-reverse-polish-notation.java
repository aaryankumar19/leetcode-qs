// class Solution {
//     public int evalRPN(String[] tokens) {
//         int len = tokens.length;
//         Stack<Integer> s = new Stack<>();

//         for(int i=0; i<len; i++){
//             if(tokens[i].equals("+")){
//                 s.push(s.pop()+s.pop());
//             }
//             else if(tokens[i].equals("-")){
//                 s.push((s.pop()-s.pop())*-1);
//             }
//             else if(tokens[i].equals("*")){
//                 s.push(s.pop()*s.pop());
//             }
//             else if(tokens[i].equals("/")){
//                 int first = s.pop();
//                 int second = s.pop();
//                 s.push(second/first);
//             }
//             else{
//                 s.push(Integer.parseInt(tokens[i]));
//             }
//         }

//         return s.peek();
//     }
// }


//This took 4-5ms to execute. Maybe I can do with raw stack implementation

class Solution {
    public int evalRPN(String[] tokens) {
        int len = tokens.length;
        int[] s = new int[len];
        int pos=-1;

        for(int i=0; i<len; i++){
            if(tokens[i].equals("+")){
                int a = s[pos--];
                int b = s[pos--];
                s[++pos] = a+b;
            }
            else if(tokens[i].equals("-")){
                int a = s[pos--];
                int b = s[pos--];
                s[++pos] = b-a;
            }
            else if(tokens[i].equals("*")){
                int a = s[pos--];
                int b = s[pos--];
                s[++pos] = a*b;
            }
            else if(tokens[i].equals("/")){
                int a = s[pos--];
                int b = s[pos--];
                s[++pos] = b/a;
            }
            else{
                s[++pos] = Integer.parseInt(tokens[i]);
            }
        }

        return s[pos];
    }
}