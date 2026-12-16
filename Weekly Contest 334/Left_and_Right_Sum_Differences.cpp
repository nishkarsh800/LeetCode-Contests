/*
Problem Statement:

Given a 0-indexed integer array nums, find a 0-indexed integer array answer where:
- answer.length == nums.length.
- answer[i] = |leftSum[i] - rightSum[i]|.

Where:
- leftSum[i] is the sum of elements to the left of the index i in the array nums. If there is no such element, leftSum[i] = 0.
- rightSum[i] is the sum of elements to the right of the index i in the array nums. If there is no such element, rightSum[i] = 0.

Return the array answer.

Example:

Input: nums = [10,4,8,3]
Output: [15,1,11,22]
Explanation:
The array leftSum is [0,10,14,22] and the array rightSum is [15,11,3,0].
The array answer is [|0 - 15|,|10 - 11|,|14 - 3|,|22 - 0|] = [15,1,11,22].

Approach (Prefix Sum):

1. Compute the total sum of all elements in nums as rightSum.
2. Maintain a running leftSum initialized to 0.
3. For each element nums[i]:
   - Subtract nums[i] from rightSum so it represents the sum of elements to the right of i.
   - Store abs(leftSum - rightSum) in ans[i].
   - Add nums[i] to leftSum for the next index.
4. Return ans.
*/

class Solution
{
public:
    vector<int> leftRightDifference(vector<int>& nums)
    {
        int n = nums.size();
        int rightSum = 0;
        for (int num : nums)
        {
            rightSum += num;
        }

        vector<int> ans(n);
        int leftSum = 0;
        for (int i = 0; i < n; i++)
        {
            rightSum -= nums[i];
            ans[i] = abs(leftSum - rightSum);
            leftSum += nums[i];
        }
        return ans;
    }
};

/*
Time Complexity: O(n)
Space Complexity: O(1) (excluding the output array)
*/
