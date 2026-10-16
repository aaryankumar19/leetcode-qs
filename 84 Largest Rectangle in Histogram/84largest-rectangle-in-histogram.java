
class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<int[]> st = new Stack<>();
        int maxArea = 0;
        int n = heights.length;

        for (int i = 0; i < n; i++) {
            int start = i;

            while (!st.isEmpty() && heights[i] < st.peek()[1]) {
                int[] popped = st.pop();

                maxArea = Math.max(maxArea, popped[1] * (i - popped[0]));
                start = popped[0];
            }

            st.push(new int[]{start, heights[i]});
        }

        while (!st.isEmpty()) {
            int[] popped = st.pop();

            maxArea = Math.max(maxArea, popped[1] * (n - popped[0]));
        }

        return maxArea;
    }
}
