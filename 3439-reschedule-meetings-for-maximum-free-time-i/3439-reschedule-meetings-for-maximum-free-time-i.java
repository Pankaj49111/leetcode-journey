class Solution {
    public int maxFreeTime(int eventTime, int k, int[] startTime, int[] endTime) {
        int n = startTime.length;

        int[] gaps = new int[n + 1];
        gaps[0] = startTime[0];

        for (int i = 1; i < n; i++) {
            gaps[i] = startTime[i] - endTime[i - 1];
        }
        gaps[n] = eventTime - endTime[n - 1];

        int windowSize = k + 1;
        int sum = 0;
        int maxFreeTime = 0;

        for (int i = 0; i < gaps.length; i++) {
            sum += gaps[i];

            // Maintain window size
            if (i >= windowSize) {
                sum -= gaps[i - windowSize];
            }

            // Update answer when window is complete
            if (i >= windowSize - 1) {
                maxFreeTime = Math.max(maxFreeTime, sum);
            }
        }
        return maxFreeTime;
    }
}
