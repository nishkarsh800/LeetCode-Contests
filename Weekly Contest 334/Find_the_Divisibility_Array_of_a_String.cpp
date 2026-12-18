/*
Problem Statement:

You are given a 0-indexed string word of length n consisting of digits, and a positive integer m.
The divisibility array div of word is an integer array of length n such that:
- div[i] = 1 if the numeric value of word[0,...,i] is divisible by m, or
- div[i] = 0 otherwise.

Return the divisibility array of word.

Example:

Input: word = "998244353", m = 3
Output: [1,1,0,0,0,1,1,0,0]
Explanation: There are only 4 prefixes that are divisible by 3: "9", "99", "998244", and "9982443".

Approach (Modular Arithmetic):

1. Maintain a running remainder rem = 0 using long long to avoid overflow when m is large.
2. Iterate over each character c in word:
   - Update rem = (rem * 10 + (c - '0')) % m.
   - If rem == 0, the prefix up to this index is divisible by m, so append 1; otherwise append 0.
3. Return the resulting array.
*/

class Solution
{
public:
    vector<int> divisibilityArray(string word, int m)
    {
        int n = word.size();
        vector<int> div(n, 0);
        long long rem = 0;

        for (int i = 0; i < n; i++)
        {
            rem = (rem * 10 + (word[i] - '0')) % m;
            if (rem == 0)
            {
                div[i] = 1;
            }
        }
        return div;
    }
};

/*
Time Complexity: O(n)
Space Complexity: O(1) (excluding the output array)
*/
