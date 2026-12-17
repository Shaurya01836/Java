class Solution {
    public int sumOfPrimesInRange(int n) {

        int reverse = 0, temp = n, res = 0;

        while (temp > 0) {
            reverse = (reverse * 10) + temp % 10;
            temp /= 10;
        }

        int left = Math.min(n, reverse), right = Math.max(n, reverse);

        for (int i = left; i <= right; i++) {
            if (i == 1)
                continue;

            boolean flag = true;

            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    flag = false;
                    break;
                }
            }

            if (flag)
                res += i;

        }

        return res;
    }
}