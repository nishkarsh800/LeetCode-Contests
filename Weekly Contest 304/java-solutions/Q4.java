/*
Problem Statement:

You are given a directed graph of n nodes numbered from 0 to n - 1, where each node has at most one outgoing edge.
The graph is replented with a given 0-indexed array edges of size n, indicating that there is a directed edge from node i to node edges[i]. If there is no outgoing edge from node i, then edges[i] == -1.
Return the length of the longest cycle in the graph. If no cycle exists, return -1.
A cycle is a path that starts and ends at the same node.

Approach: (DFS)

1. Create a variable 'l' to store the length of longest cycle and initialize to 1
2. Start from the First directed edge node and traverse using DFS till last edge
3. Traverse until you find a visited node or an end
4. While traversing assign each visited nodes to count-1
5. Check if cycle present in graph, if not found till end return l
6. If cycle present in graph, asssign 'l' to size of largest cycle.
7. Return 'l' after all nodes are visited.
*/

import java.util.Arrays;

class Q4 {
    public int longestCycle(int[] edges) {
        int n = edges.length;
        int longest = -1;

        // Stores global step index when node was visited; -1 means unvisited
        int[] visitedStep = new int[n];
        Arrays.fill(visitedStep, -1);

        int globalStep = 0;

        for (int i = 0; i < n; i++) {
            if (visitedStep[i] != -1) {
                continue;
            }

            // Maps node -> step index within THIS path traversal
            int startStep = globalStep;
            java.util.Map<Integer, Integer> pathStep = new java.util.HashMap<>();

            int curr = i;
            while (curr != -1) {
                if (pathStep.containsKey(curr)) {
                    // Cycle found within current traversal
                    int cycleLength = globalStep - pathStep.get(curr);
                    longest = Math.max(longest, cycleLength);
                    break;
                }

                // Already visited in a previous traversal; cannot form a new cycle
                if (visitedStep[curr] != -1) {
                    break;
                }

                pathStep.put(curr, globalStep);
                visitedStep[curr] = globalStep;
                globalStep++;
                curr = edges[curr];
            }
        }

        return longest;
    }
}
/*
Time Complexity: O(n)
Space Complexity: O(1)
*/