class Solution {
    public boolean minEatHrs(int[] piles, int hrs, int mid) {
        long minHrs = 0;

        for (int i = 0; i < piles.length; i++) {
            minHrs += (piles[i] + mid - 1) / mid;
        }

        return minHrs <= hrs;
    }

    public int minEatingSpeed(int[] piles, int hrs) {
        int low = 1, high = Arrays.stream(piles).max().getAsInt();

        int result = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (minEatHrs(piles, hrs, mid)) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return result;
    }
}
