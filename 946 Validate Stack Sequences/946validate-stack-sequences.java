class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> s = new Stack<>();
        int track=0;

        for(int i=0;i<pushed.length;i++){
            int n = pushed[i];
            s.push(n);

            while(!s.isEmpty() && s.peek()==popped[track]){
                s.pop();
                track++;
            }
        }

        if(s.isEmpty()){
            return true;
        }
        return false;
    }
}