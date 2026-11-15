// class Solution {
//     public List<List<String>> solveNQueens(int n) {
//         List<List<String>> ans = new ArrayList<>();
        
//         char[][] board = new char[n][n];

//         for(int i=0;i<n;i++){
//             Arrays.fill(board[i], '.');
//         }


//         // we are going row wise and not column wise
//         backtrack(0, board, ans, n);

//         return ans;
//     }

//     void backtrack(int row, char[][] board, List<List<String>> ans, int n){
//         if(row==n){
//             List<String> temp = new ArrayList<>();

//             for(int i=0;i<n;i++){
//                 temp.add(new String(board[i]));
//             }

//             ans.add(temp);
//             return;
//         }

//         for(int col=0; col<n; col++){
//             if(isSafe(row, col, board, n)){
//                 board[row][col] = 'Q';
//                 backtrack(row+1, board, ans, n);
//                 board[row][col] = '.';
//             }
//         }


//     }

//     boolean isSafe(int row, int col, char[][] board, int n){
//         // check that column
//         for(int i=0;i<row;i++){
//             if(board[i][col]=='Q'){
//                 return false;
//             }
//         }

//         // check top left
//         for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--){
//             if(board[i][j]=='Q'){
//                 return false;
//             }
//         }


//         // check top right
//         for(int i=row-1, j=col+1; i>=0 && j<n; i--, j++){
//             if(board[i][j]=='Q'){
//                 return false;
//             }
//         }

//         return true;
//     }
// }


/*
Optimized solution using hashing. Instead of hashmap, i m just using arrays.
Check the implementation below
*/

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        
        char[][] board = new char[n][n];

        for(int i=0;i<n;i++){
            Arrays.fill(board[i], '.');
        }

        int[] topCol = new int[n];
        int[] topLeft = new int[2*n-1];
        int[] topRight = new int[2*n-1];
        // we are going row wise and not column wise
        backtrack(0, board, ans, n, topCol, topLeft, topRight);

        return ans;
    }

    void backtrack(int row, char[][] board, List<List<String>> ans, int n,
    int[] topCol,
    int[] topLeft,
    int[] topRight
    ){
        if(row==n){
            List<String> temp = new ArrayList<>();

            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }

            ans.add(temp);
            return;
        }

        for(int col=0; col<n; col++){
            if(topCol[col]==0 && topLeft[row+col]==0 && topRight[n-1+col-row]==0){
                board[row][col]='Q';
                topCol[col]=1;
                topLeft[row+col]=1;
                topRight[n-1+col-row]=1;
                backtrack(row+1, board, ans, n, topCol, topLeft, topRight);
                topCol[col]=0;
                topLeft[row+col]=0;
                topRight[n-1+col-row]=0;
                board[row][col]='.';
            }
            
            // if(isSafe(row, col, board, n)){
            //     board[row][col] = 'Q';
            //     backtrack(row+1, board, ans, n);
            //     board[row][col] = '.';
            // }
        }


    }
}