public class BishopHeuristicSolver {

    private int[][] board;
    private boolean[] mainDiagonalUsed;
    private boolean[] antiDiagonalUsed;
    private int n;
    private int count = 0;

    public BishopHeuristicSolver(int size) {
        this.n = size;
        this.board = new int[n][n];
        this.mainDiagonalUsed = new boolean[2 * n];
        this.antiDiagonalUsed = new boolean[2 * n];
    }

    public void solve() {
        long start = System.currentTimeMillis();

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                int mainDiag = row + col;
                int antiDiag = row - col + n;
                if (!mainDiagonalUsed[mainDiag] && !antiDiagonalUsed[antiDiag]) {
                    board[row][col] = 1;
                    mainDiagonalUsed[mainDiag] = true;
                    antiDiagonalUsed[antiDiag] = true;
                    count++;
                }
            }
        }

        long end = System.currentTimeMillis();

        System.out.println("Euristinis rikių kiekis: " + count);
        System.out.println("Skaičiavimo trukmė: " + (end - start) + " ms");
    }

    public void printBoard() {
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                System.out.print((board[row][col] == 1 ? "x" : "-") + " ");
            }
            System.out.println();
        }
    }
}