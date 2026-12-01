class Solution {
    long ab = 0, bc = 0, ca = 0, abc = 0;

    public int nthUglyNumber(int n, int a, int b, int c) {
        ab = LCM(a, b);
        bc = LCM(b, c);
        ca = LCM(c, a);
        abc = LCM(ab, c);
        long low = 1, high = 2000000000L;
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (enough(n, a, b, c, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return (int) low;
    }

    private boolean enough(int n, int a, int b, int c, long mid) {
        return (mid / a + mid / b + mid / c + mid / abc) - (mid / ab + mid / bc + mid / ca) >= n;
    }

    long LCM(long a, long b) {
        return (a / GCD(a, b)) * b;
    }

    long GCD(long a, long b) {
        if (b == 0) {
            return a;
        }
        return GCD(b, a % b);
    }
}
