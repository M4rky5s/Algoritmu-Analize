public class BishopSolver {

    private int[][] board;
    private int[][] bestBoard;
    private boolean[] mainDiagonalUsed;
    private boolean[] antiDiagonalUsed;

    private int n;
    private int maxBishops;
    private long steps = 0;

    public BishopSolver(int size){
        this.n = size;
        this.board = new int[n][n];
        this.bestBoard = new int[n][n];
        this.maxBishops = 0;

        // Diagonal arrays: max index = 2n - 1
        this.mainDiagonalUsed = new boolean[2 * n];
        this.antiDiagonalUsed = new boolean[2 * n];
    }

    public void solve(){
        long start = System.currentTimeMillis();
        backtrack(0, 0, 0);
        long end = System.currentTimeMillis();

        System.out.println("Didžiausias rikių skaičius: " + maxBishops);
        System.out.println("Skaičiavimo trukmė: " + (end - start) + " ms");
    }

    private void backtrack(int row, int col, int count){
        steps++;
        if (steps % 1_000_000 == 0) {
            System.out.println("Žingsniai: " + steps + ", max rikių: " + maxBishops);
        }

        if (col == n) {
            row++;
            col = 0;
        }

        if (row == n) {
            if (count > maxBishops) {
                maxBishops = count;
                for (int i = 0; i < n; i++) {
                    System.arraycopy(board[i], 0, bestBoard[i], 0, n);
                }
            }
            return;
        }

        int left = (n * n) - (row * n + col);
        if (count + left <= maxBishops) return;

        int mainDiag = row + col;
        int antiDiag = row - col + n;

        if (!mainDiagonalUsed[mainDiag] && !antiDiagonalUsed[antiDiag]) {
            // Padedam rikį
            board[row][col] = 1;
            mainDiagonalUsed[mainDiag] = true;
            antiDiagonalUsed[antiDiag] = true;

            backtrack(row, col + 1, count + 1);

            // Atlaisvinam rikio vietą
            board[row][col] = 0;
            mainDiagonalUsed[mainDiag] = false;
            antiDiagonalUsed[antiDiag] = false;
        }

        // Bandom praleisti šį langelį
        backtrack(row, col + 1, count);
    }

    public void printBoard(){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print((bestBoard[i][j] == 1 ? "x" : "-") + " ");
            }
            System.out.println();
        }
    }

    public int getMaxBishops(){
        return maxBishops;
    }
}