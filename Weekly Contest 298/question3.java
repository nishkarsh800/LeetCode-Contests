/*
Problem: Longest Binary Subsequence Less Than or Equal to K
Link: https://leetcode.com/problems/longest-binary-subsequence-less-than-or-equal-to-k/

Approach:
Greedy, scanning from right to left. Every '0' can always be taken, because
leading zeros do not change the value. A '1' at a position worth 'power'
(1, 2, 4, ...) is taken only if the value so far plus power stays <= k.
Rightmost bits are the cheapest, so taking them first gives the longest
subsequence. The power stops doubling once it exceeds k, which also prevents
overflow.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution
{
    public int longestSubsequence(String s, int k)
    {
        int count = 0;
        long value = 0;
        long power = 1;

        for (int i = s.length() - 1; i >= 0; i--)
        {
            if (s.charAt(i) == '0')
            {
                count++;
            }
            else if (power <= k - value)
            {
                value += power;
                count++;
            }

            if (power <= k)
            {
                power *= 2;
            }
        }
        return count;
    }
}