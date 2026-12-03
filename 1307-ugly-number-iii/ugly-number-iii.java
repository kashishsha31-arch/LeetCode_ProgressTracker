class Solution {
    private static final long MAX = 2_000_000_000L;   // answer is at most 2 billion

    public int nthUglyNumber(int n, int a, int b, int c) {
        // Overlap numbers (first common number of each pair, and of all three)
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        // Guessing range
        long low = 1, high = MAX;

        while (low < high) {
            long mid = low + (high - low) / 2;          // guess the middle

            // How many ugly numbers from 1 to mid?
            long count = mid / a + mid / b + mid / c    // add all lists
                       - mid / ab - mid / bc - mid / ac // remove double counts
                       + mid / abc;                     // add back all-three

            if (count >= n) {
                high = mid;       // reached position n: answer is mid or smaller
            } else {
                low = mid + 1;    // not reached yet: answer is bigger
            }
        }
        return (int) low;         // low == high == answer
    }

    // Greatest common divisor
    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    // Least common multiple, capped above MAX to avoid overflow
    private long lcm(long x, long y) {
        long result = x / gcd(x, y);
        if (result > (MAX + 1) / y) {
            return MAX + 1;
        }
        return result * y;
    }
}