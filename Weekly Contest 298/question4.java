/*
Problem: Selling Pieces of Wood
Link: https://leetcode.com/problems/selling-pieces-of-wood/

Approach:
Dynamic programming. dp[i][j] is the maximum money from a piece of height i
and width j. Start by filling dp[h][w] with the listed prices. For every size,
try every possible horizontal cut (splitting the height into a and i - a) and
every vertical cut (splitting the width into b and j - b), and keep the best
total of the two resulting pieces. The answer is dp[m][n]. Use long because
the totals can exceed the int range.

Time Complexity: O(m * n * (m + n) + p), where p is the number of prices
Space Complexity: O(m * n)
*/

class Solution
{
    public long sellingWood(int m, int n, int[][] prices)
    {
        long[][] dp = new long[m + 1][n + 1];

        for (int[] p : prices)
        {
            dp[p[0]][p[1]] = p[2];
        }

        for (int i = 1; i <= m; i++)
        {
            for (int j = 1; j <= n; j++)
            {
                for (int a = 1; a <= i / 2; a++)
                {
                    dp[i][j] = Math.max(dp[i][j], dp[a][j] + dp[i - a][j]);
                }
                for (int b = 1; b <= j / 2; b++)
                {
                    dp[i][j] = Math.max(dp[i][j], dp[i][b] + dp[i][j - b]);
                }
            }
        }
        return dp[m][n];
    }
}