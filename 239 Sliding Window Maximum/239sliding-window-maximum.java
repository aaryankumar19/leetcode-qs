class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> d = new ArrayDeque<>();

        int len = nums.length;

        int l=0;
        int r=0;

        int[] arr = new int[len-k+1];
        int index=0;

        // Looked easy at first, but it really wasn't
        // Simple logik, quite difficult to apply
        while(r<len){
            // keep removing from last until there are no elements or last element is greater than current
            while(!d.isEmpty() && nums[d.peekLast()]<nums[r]){
                d.pollLast();
            }

            // add it in last. Just like monotonic stack
            d.offerLast(r);

            //fucking remove the out of range elements
            if(d.peekFirst()<l){
                d.pollFirst();
            }

            // idk how it works but it does
            if (r >= k - 1) {
                arr[index++] = nums[d.peekFirst()];
                l++;
            }

            r++;
        }

        return arr;
    }
}