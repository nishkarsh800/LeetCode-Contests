
/*
Problem Name: Kth Largest Sum in a Binary Tree
Problem Number: 2583
Contest: Weekly Contest 335

Problem:
Given the root of a binary tree, calculate the sum
of nodes at every level.

Return the kth largest level sum.
If the tree has fewer than k levels, return -1.

Approach:
1. Use BFS (level order traversal).
2. Calculate the sum of each level.
3. Maintain a min-heap of size k.
4. If heap size exceeds k, remove the smallest sum.
5. The heap's top element is the kth largest sum.

Time Complexity: O(n + L log k)
Space Complexity: O(n + k)

Here, n = number of nodes and L = number of levels.
*/

import java.util.*;

class Solution {
    public long kthLargestLevelSum(TreeNode root, int k) {

        if (root == null) {
            return -1;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        PriorityQueue<Long> pq = new PriorityQueue<>();

        queue.offer(root);

        while (!queue.isEmpty()) {

            int size = queue.size();
            long sum = 0;

            for (int i = 0; i < size; i++) {

                TreeNode node = queue.poll();
                sum += node.val;

                if (node.left != null) {
                    queue.offer(node.left);
                }

                if (node.right != null) {
                    queue.offer(node.right);
                }
            }

            pq.offer(sum);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        if (pq.size() < k) {
            return -1;
        }

        return pq.peek();
    }
}
