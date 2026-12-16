
/*
Problem Name: Pass the Pillow
Problem Number: 2582
Contest: Weekly Contest 335

Problem:
There are n people standing in a line, numbered from 1 to n.
The first person holds a pillow initially.

Every second, the pillow is passed to the next person.
When it reaches the last person, the direction reverses.
Return the position of the person holding the pillow
after 'time' seconds.

Approach:
1. Start from position 1.
2. Use direction = 1 for forward movement.
3. Move one position in every second.
4. Reverse direction when position reaches 1 or n.
5. Return the final position.

Time Complexity: O(time)
Space Complexity: O(1)
*/

class Solution {
    public int passThePillow(int n, int time) {
        int position = 1;
        int direction = 1;

        while (time > 0) {
            position += direction;

            if (position == n || position == 1) {
                direction *= -1;
            }

            time--;
        }

        return position;
    }
}
