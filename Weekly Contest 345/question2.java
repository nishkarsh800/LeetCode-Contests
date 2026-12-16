
/*
 * Problem 2683: Neighboring Bitwise XOR
 *
 * Description:
 * Given a binary array derived, determine whether
 * an original binary array exists that can produce it.
 * Each derived element is the XOR of two neighboring
 * elements of the original array.
 *
 * Approach:
 * 1. Initialize xor to 0.
 * 2. XOR all elements of the derived array.
 * 3. Every original element appears twice.
 * 4. Since x ^ x = 0, the final XOR must be 0.
 * 5. Return true if the result is 0.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class question2{
    public boolean doesValidArrayExist(int[] derived) {
        int xor = 0;
        for (int i = 0; i < derived.length; i++) {
            xor = xor ^ derived[i];
        }
        if (xor == 0) {
            return true;
        }
        return false;
    }
}
