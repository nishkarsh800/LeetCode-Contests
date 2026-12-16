
/*
Problem Name: Number of Ways to Earn Points
Problem Number: 2585
Contest: Weekly Contest 335

Problem:
You are given a target score and different types
of questions.

Each type contains:
- count: maximum questions available of that type.
- marks: points earned from each question.

Find the number of ways to reach exactly the target
score by answering questions.

Return the answer modulo 1,000,000,007.

Approach:
1. Create a DP array where dp[s] stores the number
   of ways to obtain score s.
2. Initially, dp[0] = 1.
3. Process each question type.
4. Iterate scores backwards to avoid reusing
   the same question type.
5. Add possibilities for taking 1 to count questions.

Time Complexity: O(m * target * count)
Space Complexity: O(target)

m = number of question types.
*/

class Solution {
    public int waysToReachTarget(int target, int[][] types) {

        int MOD = 1_000_000_007;

        int[] dp = new int[target + 1];

        dp[0] = 1;

        for (int[] type : types) {

            int count = type[0];
            int marks = type[1];

            for (int score = target; score >= 0; score--) {

                if (dp[score] == 0) {
                    continue;
                }

                for (int q = 1; q <= count; q++) {

                    int newScore = score + q * marks;

                    if (newScore > target) {
                        break;
                    }

                    dp[newScore] = (int)
                        ((dp[newScore] + (long) dp[score])
                        % MOD);
                }
            }
        }

        return dp[target];
    }
}
