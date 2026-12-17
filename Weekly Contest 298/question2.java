/*
Problem: Sum of Numbers With Units Digit K
Link: https://leetcode.com/problems/sum-of-numbers-with-units-digit-k/

Approach:
If num is 0, the empty set works, so return 0. Otherwise, try using count
numbers (count = 1 to 10). The units digits of those numbers add up to
count * k. A set of size count is valid when count * k <= num and
(num - count * k) is divisible by 10, because the leftover multiple of 10 can
be added to any one number without changing its units digit. The units digit
pattern repeats every 10 counts, so checking up to 10 is enough.
Return the first valid count, or -1 if none works.

Time Complexity: O(1)
Space Complexity: O(1)
*/

class Solution
{
    public int minimumNumbers(int num, int k)
    {
        if (num == 0)
        {
            return 0;
        }

        for (int count = 1; count <= 10; count++)
        {
            int total = count * k;
            if (total > num)
            {
                break;
            }
            if ((num - total) % 10 == 0)
            {
                return count;
            }
        }
        return -1;
    }
}