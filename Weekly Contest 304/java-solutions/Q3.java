/*
Problem Statement:

You are given a directed graph of n nodes numbered from 0 to n - 1, where each node has at most one outgoing edge.
The graph is represented with a given 0-indexed array edges of size n, indicating that there is a directed edge from node i to node edges[i]. If there is no outgoing edge from i, then edges[i] == -1.
You are also given two integers node1 and node2.
Return the index of the node that can be reached from both node1 and node2, such that the maximum between the distance from node1 to that node, and from node2 to that node is minimized. If there are multiple answers, return the node with the smallest index, and if no possible answer exists, return -1.
Note that edges may contain cycles.

Approach: (DFS)

1. Create two unordered sets 'st' and 'tst'
2. Traverse from each of the node simultaneously, also identify the lower vlaue node and larger value node
3. Keep on storing the visited node in two different sets
4. Check for the occurence of first node in next set and second node in the first set
5. If found report answer, if not found till end then return -1
6. Also check for cycle, occurence of the node in the same set again. if found set it to -1 to terminate the loop.

*/
import java.util.*;

import java.util.Arrays;

class Q3 {
    public int closestMeetingNode(int[] edges, int node1, int node2) {
        int n = edges.length;
        int[] dist1 = getDistances(edges, node1);
        int[] dist2 = getDistances(edges, node2);

        int bestNode = -1;
        int minMaxDist = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (dist1[i] != -1 && dist2[i] != -1) {
                int maxDist = Math.max(dist1[i], dist2[i]);
                // Strictly '<' preserves the smallest index on ties
                if (maxDist < minMaxDist) {
                    minMaxDist = maxDist;
                    bestNode = i;
                }
            }
        }

        return bestNode;
    }

    private int[] getDistances(int[] edges, int start) {
        int n = edges.length;
        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        int curr = start;
        int d = 0;

        // If curr is -1 or already visited (cycle), stop
        while (curr != -1 && dist[curr] == -1) {
            dist[curr] = d;
            curr = edges[curr];
            d++;
        }

        return dist;
    }
}
/*
Time Complexity: O(n)
Space Complexity: O(n)
*/