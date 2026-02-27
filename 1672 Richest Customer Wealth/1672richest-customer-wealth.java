class Solution {
    public int maximumWealth(int[][] accounts) {
        int max_val = 0;
        for(int i=0; i<accounts.length; i++){
            int hold_val = 0;
            for(int j=0; j<accounts[i].length; j++){
                hold_val += accounts[i][j];
            }
            if (hold_val>max_val){
                max_val = hold_val;
            }
        }
        return max_val;
    }
}