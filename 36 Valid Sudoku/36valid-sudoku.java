class Solution {
    public boolean isValidSudoku(char[][] board) {
        // horizontal iteration
        for(int i=0;i<9;i++){
            boolean[] arr = new boolean[9];
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    continue;
                }
                int num = board[i][j]-'0'-1;
                if(arr[num]){
                    return false;
                }
                arr[num] = true;
            }
        }

        for(int i=0;i<9;i++){
            boolean[] arr = new boolean[9];
            for(int j=0;j<9;j++){
                if(board[j][i]=='.'){
                    continue;
                }
                int num = board[j][i]-'0'-1;
                if(arr[num]){
                    return false;
                }
                arr[num] = true;
            }
        }

        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {

                boolean[] seen = new boolean[9];

                for (int i = row; i < row + 3; i++) {
                    for (int j = col; j < col + 3; j++) {

                        if (board[i][j] == '.') {
                            continue;
                        }

                        int num = board[i][j] - '0' - 1;

                        if (seen[num]) {
                            return false;
                        }

                        seen[num] = true;
                    }
                }
            }
        }

        return true;
    }
}