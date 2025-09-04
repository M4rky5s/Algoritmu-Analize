public class QueenSolver {

    private int[][] board;
    private int[][] bestBoard;
    private int n;
    private int maxQueens;
    private long steps = 0;
    private boolean[] usedRows;
    private boolean[] usedCols;

    public QueenSolver(int size){
        this.n = size;
        this.board = new int[n][n];
        this.bestBoard = new int[n][n];
        this.maxQueens = 0;
        this.usedRows = new boolean[n];
        this.usedCols = new boolean[n];
    }

    public void solve(){
        long start = System.currentTimeMillis();
        backtrack(0, 0, 0);
        long end = System.currentTimeMillis();
        System.out.println("Didžiausias valdovių skaičius: " + maxQueens);
        System.out.println("Skaičiavimo trukmė: " + (end - start) + " ms");
    }

    private void backtrack(int row, int col, int count){
        steps++;
        if (steps % 1_000_000 == 0) {
            System.out.println("Žingsniai: " + steps + ", max valdovių: " + maxQueens);
        }

        if (col == n) {
            row++;
            col = 0;
        }

        if (row == n) {
            if (count > maxQueens) {
                maxQueens = count;
                for (int i = 0; i < n; i++) {
                    System.arraycopy(board[i], 0, bestBoard[i], 0, n);
                }
            }
            return;
        }

        int left = (n * n) - (row * n + col);
        if (count + left <= maxQueens) return;

        if (!usedRows[row] && !usedCols[col] && isSafe(row, col)) {
            board[row][col] = 1;
            usedRows[row] = true;
            usedCols[col] = true;

            backtrack(row, col + 1, count + 1);

            board[row][col] = 0;
            usedRows[row] = false;
            usedCols[col] = false;
        }

        backtrack(row, col + 1, count);
    }

    private boolean isSafe(int row, int col){
        for (int i = 0; i < n; i++) {
            if (i != col && board[row][i] == 1) return false;
            if (i != row && board[i][col] == 1) return false;
        }

        for (int i = 1; i < n; i++) {
            if (row - i >= 0 && col - i >= 0 && board[row - i][col - i] == 1) return false;
            if (row - i >= 0 && col + i < n && board[row - i][col + i] == 1) return false;
            if (row + i < n && col + i < n && board[row + i][col + i] == 1) return false;
            if (row + i < n && col - i >= 0 && board[row + i][col - i] == 1) return false;
        }

        return true;
    }

    public void printBoard(){
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print((bestBoard[i][j] == 1 ? "x" : "-") + " ");
            }
            System.out.println();
        }
    }

    public int getMaxQueens(){
        return maxQueens;
    }
}
