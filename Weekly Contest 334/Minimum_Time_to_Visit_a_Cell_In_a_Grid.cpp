/*
Problem Statement:

You are given a m x n matrix grid consisting of non-negative integers where grid[row][col] represents the minimum time required to be able to visit the cell (row, col), which means you can visit the cell (row, col) only when the time you visit it is greater than or equal to grid[row][col].
You are standing in the top-left cell (0, 0) in the 0th second, and you must move to any adjacent cell in the four directions: up, down, left, and right. Each move you make takes 1 second.
Return the minimum time required in which you can visit the bottom-right cell of the matrix. If you cannot visit the bottom-right cell, return -1.

Example:

Input: grid = [[0,1,3,2],[5,1,2,5],[4,3,8,6]]
Output: 7
Explanation: One of the paths that we can take is the following:
- at t = 0, we are on cell (0,0).
- at t = 1, we move to cell (0,1). It is possible because grid[0][1] <= 1.
- at t = 2, we move to cell (1,1). It is possible because grid[1][1] <= 2.
- at t = 3, we move to cell (1,2). It is possible because grid[1][2] <= 3.
- at t = 4, we move to cell (1,1). It is possible because grid[1][1] <= 4.
- at t = 5, we move to cell (1,2). It is possible because grid[1][2] <= 5.
- at t = 6, we move to cell (1,3). It is possible because grid[1][3] <= 6.
- at t = 7, we move to cell (2,3). It is possible because grid[2][3] <= 7.
The final time is 7.

Approach (Dijkstra's Algorithm with Parity Waiting):

1. If both grid[0][1] > 1 and grid[1][0] > 1, we cannot make our very first move from (0, 0), so return -1.
2. Otherwise, we can always bounce back and forth between two cells to increase time by 2 seconds per round trip.
3. Use a min-heap (priority_queue) storing {time, row, col} starting from {0, 0, 0}.
4. For each neighbor (nr, nc):
   - If time + 1 >= grid[nr][nc], we can arrive at nextTime = time + 1.
   - Otherwise, we must wait until grid[nr][nc] (or grid[nr][nc] + 1 if the parity of (grid[nr][nc] - time) is even, since each bounce takes 2 seconds and flips parity on the final step).
   - Specifically, wait = ((grid[nr][nc] - time) % 2 == 0) ? 1 : 0, and nextTime = max(time + 1, grid[nr][nc] + wait).
5. Return the time when (m - 1, n - 1) is popped from the priority queue.
*/

class Solution
{
public:
    int minimumTime(vector<vector<int>>& grid)
    {
        if (grid[0][1] > 1 && grid[1][0] > 1)
        {
            return -1;
        }

        int m = grid.size();
        int n = grid[0].size();
        vector<vector<bool>> visited(m, vector<bool>(n, false));
        priority_queue<vector<int>, vector<vector<int>>, greater<vector<int>>> pq;
        pq.push({0, 0, 0});

        int dirs[4][2] = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        while (!pq.empty())
        {
            auto curr = pq.top();
            pq.pop();
            int time = curr[0];
            int r = curr[1];
            int c = curr[2];

            if (r == m - 1 && c == n - 1)
            {
                return time;
            }
            if (visited[r][c])
            {
                continue;
            }
            visited[r][c] = true;

            for (auto& d : dirs)
            {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n || visited[nr][nc])
                {
                    continue;
                }

                int wait = ((grid[nr][nc] - time) % 2 == 0) ? 1 : 0;
                int nextTime = max(time + 1, grid[nr][nc] + wait);
                pq.push({nextTime, nr, nc});
            }
        }
        return -1;
    }
};

/*
Time Complexity: O(m * n * log(m * n))
Space Complexity: O(m * n)
*/
