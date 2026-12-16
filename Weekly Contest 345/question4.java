
import java.util.*;

/*
 * Problem 2685: Count the Number of Complete Components
 *
 * Description:
 * Given an undirected graph, count the connected
 * components where every vertex is connected to
 * every other vertex in that component.
 *
 * Approach:
 * 1. Build an adjacency list for the graph.
 * 2. Use BFS to find each connected component.
 * 3. Count the vertices and total degrees.
 * 4. Divide the degree sum by 2 to get edge count.
 * 5. Compare it with vertices * (vertices - 1) / 2.
 * 6. If both counts match, the component is complete.
 *
 * Time Complexity: O(n + E)
 * Space Complexity: O(n + E)
 */

class question4 {
    public int countCompleteComponents(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited = new boolean[n];
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;
            }
            Queue<Integer> q = new LinkedList<>();
            q.add(i);
            visited[i] = true;
            int vertices = 0;
            int degreeSum = 0;
            while (!q.isEmpty()) {
                int node = q.remove();
                vertices++;
                degreeSum += adj.get(node).size();

                for (int j = 0; j < adj.get(node).size(); j++) {
                    int next = adj.get(node).get(j);

                    if (!visited[next]) {
                        visited[next] = true;
                        q.add(next);
                    }
                }
            }
            int edgesCount = degreeSum / 2;
            int required = vertices * (vertices - 1) / 2;
            if (edgesCount == required) {
                ans++;
            }
        }
        return ans;
    }
}
