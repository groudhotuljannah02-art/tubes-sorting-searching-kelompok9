public class SortingAlgorithms {

    // ===== Algoritma sorting 1 (contoh sementara: Insertion Sort) =====
    public static void sorting1(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0) {
                Counter.tambah();            // satu perbandingan a[j] dengan key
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

    // ===== Algoritma sorting 2 (contoh sementara: Selection Sort) =====
    public static void sorting2(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < a.length; j++) {
                Counter.tambah();            // satu perbandingan a[j] dengan a[minIdx]
                if (a[j] < a[minIdx]) minIdx = j;
            }
            int tmp = a[i]; a[i] = a[minIdx]; a[minIdx] = tmp;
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


