class Solution {
    int count = 0;
    int N;

    public void solve(List<String> board, int row) {

        if (row == N) {
            count++;
            return;
        }

        for (int col = 0; col < N; col++) {

            if (isValid(board, row, col)) {

                StringBuilder sb = new StringBuilder(board.get(row));
                sb.setCharAt(col, 'Q');

                board.set(row, sb.toString());

                solve(board, row + 1);

                // Backtracking
                sb.setCharAt(col, '.');
                board.set(row, sb.toString());
            }
        }
    }

    public boolean isValid(List<String> board, int row, int col) {

        // Column check
        for (int i = 0; i < row; i++) {
            if (board.get(i).charAt(col) == 'Q')
                return false;
        }

        // Upper left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board.get(i).charAt(j) == 'Q')
                return false;
        }

        // Upper right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < N; i--, j++) {
            if (board.get(i).charAt(j) == 'Q')
                return false;
        }

        return true;
    }

    public int totalNQueens(int n) {

        N = n;

        List<String> board = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            board.add(".".repeat(n));
        }

        solve(board, 0);

        return count;
    }
}