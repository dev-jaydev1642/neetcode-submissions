class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen = new HashSet<>();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    char number = board[r][c];
                    String rowKey = number + " present in row " + r;
                    String colKey = number + " present in col " + c;
                    String boxKey = number + " present in box " + r/3 + " " + c/3;
                    if (!seen.add(rowKey) || !seen.add(colKey) || !seen.add(boxKey)) return false;
                }
            }
        }
        
        return true;
    }
}
