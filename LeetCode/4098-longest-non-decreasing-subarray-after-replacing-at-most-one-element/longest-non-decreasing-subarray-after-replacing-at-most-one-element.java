class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length, curr = 1, res = 1, maxPrefix = 1, maxSuffix = 1;

        if(n == 1) return 1 ; 

        int prefix[] = new int[n];
        int suffix[] = new int[n];

        prefix[0] = 1;
        suffix[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1])
                curr++;
            else
                curr = 1;

            prefix[i] = curr;
            maxPrefix = Math.max(maxPrefix, curr);
        }

        curr = 1;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1])
                curr++;
            else
                curr = 1;

            suffix[i] = curr;
            maxSuffix = Math.max(maxSuffix, curr);
        }

        res = Math.max(maxSuffix, maxPrefix);

        res = Math.max(res , Math.max(suffix[1] + 1, prefix[n - 2] + 1));

        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                res = Math.max(res, prefix[i - 1] + suffix[i + 1] + 1);
            } else {
                res = Math.max(res , Math.max(prefix[i - 1]+1, suffix[i + 1] + 1));
            }
        }

        return res;

    }
}