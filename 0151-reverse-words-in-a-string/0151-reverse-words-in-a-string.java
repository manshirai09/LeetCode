
class Solution {
    public String reverseWords(String s) {

        StringBuilder result = new StringBuilder();

        int i = s.length() - 1;

        while (i >= 0) {

            // Skip spaces
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }

            if (i < 0) {
                break;
            }

            // Find end of word
            int end = i;

            // Find beginning of word
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            // Append word
            if (result.length() > 0) {
                result.append(" ");
            }

            result.append(s.substring(i + 1, end + 1));
        }

        return result.toString();
    }
}