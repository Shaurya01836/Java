class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length; 
        long currSum = 0;

        long prefix[] = new long[n];
        long suffix[] = new long[n];

        for (int i = 0; i < n; i++) {
            currSum += nums[i];
            prefix[i] = currSum;
        }

        currSum = 0;

        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = currSum;
            currSum += nums[i];
        }

        long res = Long.MAX_VALUE; 
        int index = 0;

        for (int i = 0; i < n; i++) {
            long diff ;

            if (n - i - 1 == 0)
                diff = Math.abs((prefix[i] / (i + 1)));
            else
                diff = Math.abs((prefix[i] / (i + 1)) - (suffix[i] / (n - i - 1)));

            if (diff < res) {
                res = diff;
                index = i;
            }
        }

        return index;

    }
}