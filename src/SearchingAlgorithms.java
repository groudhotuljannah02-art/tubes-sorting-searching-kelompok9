public class SearchingAlgorithms {

    public static int searching1(int[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            Counter.tambah();
            if (a[i] == target) return i;
        }
        return -1;
    }

    public static int searching2(int[] a, int target) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            Counter.tambah();
            if (a[mid] == target) return mid;
            else if (a[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }
}
