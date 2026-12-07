class Solution {
    public int minimumBuckets(String hamsters) {

        int res = 0, n = hamsters.length(), last = -1;

        for (int i = 0; i < n; i++) {

            char ch = hamsters.charAt(i);

            if (ch == 'H') {

                if (i > 0 && last == i-1) {
                    continue;
                }

                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    res++;
                    last = i + 1;
                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    res++;
                    last = i - 1;
                } else {
                    return -1;
                }
            }
        }

        return res;

    }
}