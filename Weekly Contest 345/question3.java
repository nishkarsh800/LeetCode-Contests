
/*
 * Problem 2684: Maximum Number of Moves in a Grid
 *
 * Description:
 * Given an m x n grid, start from any cell in the
 * first column.
 * You can move right, right-up, or right-down.
 * The next cell must contain a strictly greater value.
 * Return the maximum number of moves possible.
 *
 * Approach:
 * 1. Start DFS from every cell in the first column.
 * 2. Check the three possible directions.
 * 3. Move only when the next cell is valid and greater.
 * 4. Store calculated answers in a DP array.
 * 5. Return the maximum number of moves.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n)
 */

class question3 {
    int[][] grid;
    int[][] dp;
    int m, n;
    public int maxMoves(int[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;
        dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = -1;
            }
        }
        int ans = 0;
        for (int i = 0; i < m; i++) {
            ans = Math.max(ans, dfs(i, 0));
        }
        return ans;
    }
    int dfs(int row, int col) {
        if (dp[row][col] != -1) {
            return dp[row][col];
        }
        int max = 0;

        for (int i = -1; i <= 1; i++) {
            int newRow = row + i;
            int newCol = col + 1;
            if (newRow >= 0 && newRow < m &&
                newCol < n &&
                grid[newRow][newCol] > grid[row][col]) {

                max = Math.max(max, 1 + dfs(newRow, newCol));
            }
        }
        dp[row][col] = max;
        return max;
    }
}
