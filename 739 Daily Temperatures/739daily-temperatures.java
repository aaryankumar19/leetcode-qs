class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int len = temperatures.length;
        int[] arr = new int[len];

        Stack<Integer> s = new Stack<>();

        for(int i=len-1; i>=0; i--){
            while(!s.empty() && temperatures[i]>=temperatures[s.peek()]){
                s.pop();
            }
            if(s.empty()){
                arr[i]=0;
            }
            else{
                arr[i]=s.peek()-i;
            }
            s.push(i);
        }

        return arr;
    }
}