class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen = new HashSet<>();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    char currValue = board[r][c];
                    String rowKey = currValue + " present in row " + r;
                    String colKey = currValue + " present in col " + c;
                    String boxKey = currValue + " present in box " + r/3 + " " + c/3;
                    if (!seen.add(rowKey) || !seen.add(colKey) || !seen.add(boxKey)) return false;
                }
            }
        }
        return true;
    }
}
