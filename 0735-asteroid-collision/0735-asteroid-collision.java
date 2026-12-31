import java.util.*;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> stack = new Stack<>();

        for (int curr : asteroids) {

            boolean alive = true;

            while (alive && curr < 0 &&
                   !stack.isEmpty() && stack.peek() > 0) {

                if (Math.abs(stack.peek()) < Math.abs(curr)) {

                    stack.pop();

                } 
                else if (Math.abs(stack.peek()) == Math.abs(curr)) {

                    stack.pop();
                    alive = false;

                } 
                else {

                    alive = false;
                }
            }

            if (alive) {
                stack.push(curr);
            }
        }

        int[] result = new int[stack.size()];

        for (int i = 0; i < stack.size(); i++) {
            result[i] = stack.get(i);
        }

        return result;
    }
}
