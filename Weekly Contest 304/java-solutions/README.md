# LeetCode Weekly Contest 304 - Java Solutions

Java solutions to the four problems of LeetCode Weekly Contest 304.

| # | File | Problem | Technique | Time | Space |
|---|------|---------|-----------|------|-------|
| 1 | `Q1.java` | Make Array Zero by Subtracting Equal Amounts | Greedy + HashSet | O(n) | O(n) |
| 2 | `Q2.java` | Maximum Number of Groups Entering a Competition | Greedy + Sorting | O(n log n) | O(1) extra |
| 3 | `Q3.java` | Find Closest Node to Given Two Nodes | Graph traversal (distance arrays) | O(n) | O(n) |
| 4 | `Q4.java` | Longest Cycle in a Graph | Graph traversal (cycle detection) | O(n) | O(n) |

---

## Q1 - Make Array Zero by Subtracting Equal Amounts

**Problem:** Given a non-negative integer array `nums`, in one operation choose a positive integer `x` that is at most the smallest non-zero element, and subtract `x` from every positive element. Return the minimum number of operations to make every element 0.

**Approach (Greedy):**
1. Each operation can eliminate exactly one distinct positive value (subtract the current smallest non-zero value).
2. Insert all elements into a `HashSet`.
3. If the set contains `0`, return `size - 1`; otherwise return `size`.

**Complexity:** Time O(n), Space O(n).

---

## Q2 - Maximum Number of Groups Entering a Competition

**Problem:** Given positive integer array `grades`, split students into ordered non-empty groups so that both the sum of grades and the number of students strictly increase from one group to the next. Return the maximum number of groups.

**Approach (Greedy):**
1. Sort `grades` in ascending order.
2. Put the smallest grades in the earliest groups. Group `i` gets `i` students, so sizes are 1, 2, 3, ... which automatically makes sums strictly increase.
3. Keep forming groups while enough students remain for the next required size.
4. Return the number of groups formed.

**Complexity:** Time O(n log n) for the sort, Space O(1) extra (in-place sort).

---

## Q3 - Find Closest Node to Given Two Nodes

**Problem:** In a directed graph where each node has at most one outgoing edge (`edges[i]`, or `-1`), given `node1` and `node2`, return the node reachable from both that minimizes the maximum of the two distances. Ties go to the smallest index; return `-1` if no such node exists. Cycles are possible.

**Approach:**
1. Because each node has at most one outgoing edge, walking from a start node follows a single chain.
2. `getDistances` walks from a start node, recording each node's distance, and stops at `-1` or at an already visited node (cycle).
3. Compute distance arrays for `node1` and `node2`.
4. Scan all nodes reachable from both, pick the one with the smallest `max(dist1, dist2)`. Using strict `<` keeps the smallest index on ties.

**Complexity:** Time O(n), Space O(n).

---

## Q4 - Longest Cycle in a Graph

**Problem:** In a directed graph where each node has at most one outgoing edge, return the length of the longest cycle, or `-1` if there is none.

**Approach:**
1. Keep a global step counter and a `visitedStep` array (`-1` means unvisited).
2. For each unvisited node, walk along the edges while recording the step at which each node was seen in the current path (`HashMap`).
3. If the walk reaches a node already seen in the current path, a cycle is found: its length is `globalStep - stepWhereNodeWasFirstSeen`. Update the maximum.
4. If the walk reaches a node from an earlier traversal, or `-1`, stop; no new cycle can form there.
5. Return the longest cycle length found.

**Complexity:** Time O(n) since every node is visited once, Space O(n) for `visitedStep` and the per-path map.

---

## How to Compile and Run

Each file contains a single class with one solution method and no `main`, since the code is meant to be submitted to LeetCode. To test locally, add a small driver class, for example:

```java
public class Main {
    public static void main(String[] args) {
        Q1 q = new Q1();
        System.out.println(q.minimumOperations(new int[]{1, 5, 0, 3, 5})); // 3
    }
}
```

Then compile and run:

```bash
javac Q1.java Main.java
java Main
```

Requires JDK 8 or newer.
