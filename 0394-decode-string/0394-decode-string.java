import java.util.*;

class Solution {
    public String decodeString(String s) {

        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();

        StringBuilder currentString = new StringBuilder();
        int currentNumber = 0;

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {
                currentNumber = currentNumber * 10 + (ch - '0');
            }

            else if (ch == '[') {
                countStack.push(currentNumber);
                stringStack.push(currentString.toString());

                currentNumber = 0;
                currentString = new StringBuilder();
            }

            else if (ch == ']') {
                int repeat = countStack.pop();

                StringBuilder decoded =
                    new StringBuilder(stringStack.pop());

                for (int i = 0; i < repeat; i++) {
                    decoded.append(currentString);
                }

                currentString = decoded;
            }

            else {
                currentString.append(ch);
            }
        }

        return currentString.toString();
    }
}