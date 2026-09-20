class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int len = nums.length;

        Stack<Integer> s = new Stack<>();
        int[] arr = new int[len];

        for(int i=2*len-1; i>=0; i--){
            int num=nums[i%len];
            while(!s.empty() && num>=s.peek()){
                s.pop();
            }
            if(s.empty()){
                // map.put(num, -1);
                arr[i%len]=-1;
            }
            else{
                // map.put(num, s.peek());
                arr[i%len] = s.peek();
            }
            s.push(num);
        }

        return arr;
    }
}