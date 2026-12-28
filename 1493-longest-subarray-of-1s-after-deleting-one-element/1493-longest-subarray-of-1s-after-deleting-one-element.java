class Solution {
    public int longestSubarray(int[] nums) {

        int left = 0;
        int zeroCount = 0;
        int maxLength = 0;

        for (int right = 0; right < nums.length; right++) {

            // Count zeros
            if (nums[right] == 0) {
                zeroCount++;
            }

            // Shrink window if more than one zero
            while (zeroCount > 1) {

                if (nums[left] == 0) {
                    zeroCount--;
                }

                left++;
            }

            // Subtract 1 because deletion is compulsory
            maxLength = Math.max(maxLength, right - left);
        }

        return maxLength;
    }
}