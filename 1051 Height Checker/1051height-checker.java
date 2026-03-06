class Solution {
    public int heightChecker(int[] heights) {
        int[] height2 = heights.clone();
        int total=0;
        Arrays.sort(height2);
        System.out.println(height2);
        int n = heights.length;
        
        for(int i=0;i<n;i++){
            if(heights[i]!=height2[i]){
                total++;
            }
        }
        return total;
    }
}