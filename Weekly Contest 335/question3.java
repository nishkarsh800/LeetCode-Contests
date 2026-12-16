
/*
Problem Name: Split the Array to Make Coprime Products
Problem Number: 2584
Contest: Weekly Contest 335

Problem:
Given an integer array nums, find the smallest index
to split the array into two non-empty parts such that
the product of the elements in the left part and the
product of the elements in the right part are coprime.

Return the split index. If no valid split exists,
return -1.

Approach:
1. Find the last occurrence of every prime factor.
2. Traverse the array from left to right.
3. Track the farthest last occurrence of all prime
   factors seen so far.
4. When the current index reaches that farthest
   occurrence, a valid split is possible.
5. Return the earliest valid split.

Time Complexity: O(M log log M + n log M)
Space Complexity: O(M)

M = maximum value in nums.
*/

class Solution {
    public int findValidSplit(int[] nums) {

        int n = nums.length;
        int max = 0;

        for (int num : nums) {
            max = Math.max(max, num);
        }

        int[] spf = new int[max + 1];

        for (int i = 2; i <= max; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= max; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }

        int[] last = new int[max + 1];

        for (int i = 0; i < n; i++) {

            int num = nums[i];

            while (num > 1) {
                int prime = spf[num];

                last[prime] = i;

                while (num % prime == 0) {
                    num /= prime;
                }
            }
        }

        int farthest = 0;

        for (int i = 0; i < n - 1; i++) {

            int num = nums[i];

            while (num > 1) {
                int prime = spf[num];

                farthest = Math.max(farthest, last[prime]);

                while (num % prime == 0) {
                    num /= prime;
                }
            }

            if (farthest == i) {
                return i;
            }
        }

        return -1;
    }
}
