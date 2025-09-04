public class KnightSolver {

    private int[][] board;
    private int[][] bestBoard;
    private int n;
    private int maxKnights;
    private int steps = 0; // Skaičiuoti rekursijos žingsnius

    // Žirgo ėjimo kryptys (L forma)
    private final int[] dx = {-2, -1, 1, 2, 2, 1, -1, -2};
    private final int[] dy = {1, 2, 2, 1, -1, -2, -2, -1};

    public KnightSolver(int size) {
        this.n = size;
        this.board = new int[n][n];
        this.bestBoard = new int[n][n];
        this.maxKnights = 0;
    }

    public void solve() {
        long start = System.currentTimeMillis();

        backtrack(0, 0, 0);

        long end = System.currentTimeMillis();
        System.out.println("Didžiausias žirgų kiekis: " + maxKnights);
        System.out.println("Skaičiavimo trukmė: " + (end - start) + " ms");
    }

    private void backtrack(int row, int col, int count) {
        steps++;
        if (steps % 1_000_000 == 0) {
            System.out.println("Žingsniai: " + steps + ", max žirgų: " + maxKnights);
        }

        // Euristinis ribojimas – jei jau nebegalim pagerinti rezultato, grįžtam
        int leftSquares = (n * n) - (col * n + row);
        if (count + leftSquares <= maxKnights) return;

        if (col == n) {
            if (count > maxKnights) {
                maxKnights = count;
                for (int i = 0; i < n; i++) {
                    System.arraycopy(board[i], 0, bestBoard[i], 0, n);
                }
            }
            return;
        }

        int nextRow = (row == n - 1) ? 0 : row + 1;
        int nextCol = (row == n - 1) ? col + 1 : col;

        if (isSafe(row, col)) {
            board[row][col] = 1;
            backtrack(nextRow, nextCol, count + 1);
            board[row][col] = 0;
        }

        backtrack(nextRow, nextCol, count);
    }

    private boolean isSafe(int row, int col) {
        for (int i = 0; i < 8; i++) {
            int newRow = row + dx[i];
            int newCol = col + dy[i];

            if (newRow >= 0 && newCol >= 0 && newRow < n && newCol < n) {
                if (board[newRow][newCol] == 1) {
                    return false;
                }
            }
        }
        return true;
    }

    public void printBoard() {
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                System.out.print((bestBoard[row][col] == 1 ? "x" : "-") + " ");
            }
            System.out.println();
        }
    }

    public int getMaxKnights() {
        return maxKnights;
    }
}
