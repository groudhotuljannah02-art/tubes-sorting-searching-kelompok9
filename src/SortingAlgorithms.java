public class SortingAlgorithms {
    public static void sorting1(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0) {
                Counter.tambah();
                if (a[j] > key) {
                    a[j + 1] = a[j];
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = key;
        }
    }

    public static void sorting2(int[] a) {
        if (a.length > 1) {
            quickSort(a, 0, a.length - 1);
        }
    }

    private static void quickSort(int[] a, int low, int high) {
        if (low >= high) return;

        int pivot = a[low + (high - low) / 2];
        int i = low;
        int j = high;

        while (i <= j) {
            while (true) {
                Counter.tambah();
                if (a[i] < pivot) i++;
                else break;
            }
            while (true) {
                Counter.tambah();
                if (a[j] > pivot) j--;
                else break;
            }
            if (i <= j) {
                int tmp = a[i];
                a[i] = a[j];
                a[j] = tmp;
                i++;
                j--;
            }
        }

        if (j - low < high - i) {
            quickSort(a, low, j);
            quickSort(a, i, high);
        } else {
            quickSort(a, i, high);
            quickSort(a, low, j);
        }
    }
    public static boolean sudahTerurut(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) {
                return false;
            }
        }
        return true;
    }
}