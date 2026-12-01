
class Solution {

    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    long count(long mid, int a, int b, int c) {

        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        return mid / a + mid / b + mid / c
             - mid / ab - mid / ac - mid / bc
             + mid / abc;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = Math.min(a, Math.min(b, c));
        long high = low * n;

        while (low < high) {

            long mid = low + (high - low) / 2;

            if (count(mid, a, b, c) < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return (int) low;
    }
}
