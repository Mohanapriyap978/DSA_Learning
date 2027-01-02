class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return countAtMost(arr, r) - countAtMost(arr, l - 1);
    }

    private int countAtMost(int[] arr, int bound) {
        if (bound < 0) return 0;

        int total = 0;
        int streak = 0;

        for (int val : arr) {
            if (val <= bound) {
                streak++;
                total += streak;
            } else {
                streak = 0;
            }
        }
        return total;
    }
}
