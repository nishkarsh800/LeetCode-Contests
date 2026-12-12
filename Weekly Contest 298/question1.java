/*
Problem: Greatest English Letter in Upper and Lower Case
Link: https://leetcode.com/problems/greatest-english-letter-in-upper-and-lower-case/

Approach:
Keep two boolean arrays of size 26, one for lowercase letters seen and one for
uppercase letters seen. Then check from 'Z' down to 'A' and return the first
letter present in both arrays. If none matches, return an empty string.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution
{
    public String greatestLetter(String s)
    {
        boolean[] lower = new boolean[26];
        boolean[] upper = new boolean[26];

        for (char c : s.toCharArray())
        {
            if (Character.isLowerCase(c))
            {
                lower[c - 'a'] = true;
            }
            else
            {
                upper[c - 'A'] = true;
            }
        }

        for (int i = 25; i >= 0; i--)
        {
            if (lower[i] && upper[i])
            {
                return String.valueOf((char) ('A' + i));
            }
        }
        return "";
    }
}