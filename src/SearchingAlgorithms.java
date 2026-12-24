public class SearchingAlgorithms {

    public static int searching1(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;

        while (low <= high && target >= a[low] && target <= a[high]) {
            if (a[low] == a[high]) {
                Counter.tambah();
                return (a[low] == target) ? low : -1;
            }

            int pos = low + (int) (((long) (target - a[low]) * (high - low))
                    / (a[high] - a[low]));

            Counter.tambah();
            if (a[pos] == target) {
                return pos;
            } else if (a[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }
        return -1;
    }
    public static int searching2(int[] a, int target) {
        int n = a.length;

        int fib2 = 0;
        int fib1 = 1;
        int fib = fib2 + fib1;
        while (fib < n) {
            fib2 = fib1;
            fib1 = fib;
            fib = fib2 + fib1;
        }

        int offset = -1;

        while (fib > 1) {
            int i = Math.min(offset + fib2, n - 1);

            Counter.tambah();
            if (a[i] < target) {
                fib = fib1;
                fib1 = fib2;
                fib2 = fib - fib1;
                offset = i;
            } else if (a[i] > target) {
                fib = fib2;
                fib1 = fib1 - fib2;
                fib2 = fib - fib1;
            } else {
                return i;
            }
        }

        if (fib1 == 1 && offset + 1 < n) {
            Counter.tambah();
            if (a[offset + 1] == target) return offset + 1;
        }
        return -1;
    }
}