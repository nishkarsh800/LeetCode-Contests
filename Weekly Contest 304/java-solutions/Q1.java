/*
Problem Statement:

You are given a non-negative integer array nums. In one operation, you must:
- Choose a positive integer x such that x is less than or equal to the smallest non-zero element in nums.
- Subtract x from every positive element in nums.
Return the minimum number of operations to make every element in nums equal to 0

Approach: (Greedy Algorithm)

1. Create an unordered set and insert elements not present in it. 
2. If the set contains 0 return size of the set
3. Else return the size of set subracted by 1
*/
import java.util.*;

class Q1 {
    public int minimumOperations(int[] nums) {
        Set<Integer> unique = new HashSet<>();
        for (int num : nums) {
            unique.add(num);
        }

        return unique.contains(0) ? unique.size() - 1 : unique.size();
    }
}
/*
Time Complexity: O(n)
Space Complexity: O(n)
*/