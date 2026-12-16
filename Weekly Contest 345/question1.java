
/*
 * Problem 2682: Find the Losers of the Circular Game
 *
 * Description:
 * There are n friends sitting in a circle.
 * Friend 1 starts with the ball.
 * The ball moves k positions on the first turn,
 * 2*k positions on the second turn, and so on.
 * The game stops when someone receives the ball twice.
 * Return all friends who never received the ball.
 *
 * Approach:
 * 1. Use a boolean array to track visited friends.
 * 2. Start from position 1.
 * 3. Move turn * k positions in every turn.
 * 4. Stop when a friend is visited again.
 * 5. Return all unvisited friends.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class question1{
    public int[] circularGameLosers(int n, int k) {
        boolean[] visited = new boolean[n + 1];
        int pos = 1;
        int turn = 1;
        while (!visited[pos]) {
            visited[pos] = true;
            pos = (pos + turn * k - 1) % n + 1;
            turn++;
        }
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                count++;
            }
        }
        int[] ans = new int[count];
        int index = 0;
        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                ans[index++] = i;
            }
        }
        return ans;
    }
}
