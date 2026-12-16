/*
Problem Statement:

You are given a 0-indexed integer array nums.
Initially, all of the indices are unmarked. You are allowed to make this operation any number of times:
- Pick two different unmarked indices i and j such that 2 * nums[i] <= nums[j], then mark both i and j.

Return the maximum possible number of marked indices in nums using the above operation any number of times.

Example:

Input: nums = [3,5,2,4]
Output: 2
Explanation: In the first operation: pick i = 2 and j = 1, the operation is allowed because 2 * nums[2] <= nums[1]. Then mark index 2 and 1.
Since there is no other valid operation, the maximum number of marked indices is 2.

Approach (Sorting + Two Pointers):

1. Sort nums in ascending order.
2. At most n / 2 pairs can be formed, so we can pair elements from the first half [0, n/2 - 1] with elements from the second half [n/2, n - 1].
3. Use two pointers: i starting at 0 and j starting at n / 2.
4. While i < n / 2 and j < n:
   - If 2 * nums[i] <= nums[j], we found a valid pair; increment both i and j and add 2 to the marked count.
   - Otherwise, increment j to find a larger element.
5. Return the total number of marked indices.
*/

class Solution
{
public:
    int maxNumOfMarkedIndices(vector<int>& nums)
    {
        sort(nums.begin(), nums.end());
        int n = nums.size();
        int i = 0;
        int j = n / 2;
        int marked = 0;

        while (i < n / 2 && j < n)
        {
            if (2LL * nums[i] <= nums[j])
            {
                marked += 2;
                i++;
                j++;
            }
            else
            {
                j++;
            }
        }
        return marked;
    }
};

/*
Time Complexity: O(n * log(n))
Space Complexity: O(1)
*/
