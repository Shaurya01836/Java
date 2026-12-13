class Solution {
    public String shiftingLetters(String s, int[] shifts) {

        int n = shifts.length;

        long suffixSum[] = new long[n];
        long currSum = 0;

        for (int i = n - 1; i >= 0; i--) {
            currSum += shifts[i];
            suffixSum[i] = currSum;
        }

        StringBuilder str = new StringBuilder();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            str.append((char) ('a' + (ch - 'a' + suffixSum[i]) % 26));
        }

        return str.toString();

    }
}