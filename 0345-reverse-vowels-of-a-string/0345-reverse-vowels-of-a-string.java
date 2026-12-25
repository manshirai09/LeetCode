class Solution {
    public String reverseVowels(String s) {
        List<Character> vowels = new ArrayList<>();

        for( char ch : s.toCharArray()) {
            if(isVowel(ch)) {
                vowels.add(ch);
            }
        }

        char[] arr = s.toCharArray();
        int j = vowels.size() -1;

        for (int i = 0; i< arr.length; i++) {
            if (isVowel(arr[i])) {
                arr[i] = vowels.get(j);
                j--;
            }
        }

        return new String(arr);
    }

    private boolean isVowel(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}