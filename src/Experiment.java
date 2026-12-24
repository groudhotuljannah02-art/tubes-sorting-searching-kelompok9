import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

public class Experiment {

    interface Pencarian { int cari(int[] a, int target); }

    static final List<Consumer<int[]>> SORTING =
            List.of(SortingAlgorithms::sorting1, SortingAlgorithms::sorting2);
    static final List<Pencarian> SEARCHING =
            List.of(SearchingAlgorithms::searching1, SearchingAlgorithms::searching2);

    static final String[] KONDISI = {"Random", "Ascending", "Descending"};
    static final String[] POSISI  = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};

    static int[] buatData() {
        int jumlahData = 10000;
        Random rand = new Random(42);
        int[] data = new int[jumlahData];
        int nilaiMinimum = 1;
        int nilaiMaksimum = 10000;

        for (int i = 0; i < jumlahData; i++) {
            data[i] = nilaiMinimum
                    + rand.nextInt(nilaiMaksimum - nilaiMinimum + 1);
        }
        return data;
    }

    public static void jalankan() throws IOException {
        int[] data = buatData();
        new File("hasil").mkdirs();
        eksperimenSorting(data);
        eksperimenSearching(data);
        System.out.println("\nSelesai. Hasil tersimpan di hasil/tabel_sorting.csv dan hasil/tabel_searching.csv");
    }

    static int[] kondisiData(int[] awalan, String kondisi) {
        int[] c = awalan.clone();
        if (!kondisi.equals("Random")) Arrays.sort(c);
        if (kondisi.equals("Descending")) {
            for (int i = 0, j = c.length - 1; i < j; i++, j--) {
                int t = c[i]; c[i] = c[j]; c[j] = t;
            }
        }
        return c;
    }

    static boolean terurut(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i - 1] > a[i]) return false;
        return true;
    }

    static void eksperimenSorting(int[] data) throws IOException {
        try (PrintWriter out = new PrintWriter("hasil/tabel_sorting.csv")) {
            out.println("Algoritma;Ukuran;Kondisi;Rata-rata waktu (ns);Perbandingan;Hasil benar");
            System.out.println("=== EKSPERIMEN SORTING ===");
            for (int a = 0; a < SORTING.size(); a++) {
                for (int n : Config.UKURAN) {
                    for (String kondisi : KONDISI) {
                        int[] dasar = kondisiData(Arrays.copyOf(data, n), kondisi);
                        SORTING.get(a).accept(dasar.clone());              // pemanasan (tidak dicatat)
                        long total = 0, banding = 0;
                        boolean benar = true;
                        for (int r = 0; r < Config.PENGULANGAN; r++) {
                            int[] salin = dasar.clone();                   // kembalikan ke kondisi awal
                            Counter.reset();
                            long t0 = System.nanoTime();
                            SORTING.get(a).accept(salin);
                            long t1 = System.nanoTime();
                            total += t1 - t0;
                            banding = Counter.perbandingan;
                            if (!terurut(salin)) benar = false;
                        }
                        long rata = total / Config.PENGULANGAN;
                        String baris = String.join(";", Config.NAMA_SORTING[a], String.valueOf(n),
                                kondisi, String.valueOf(rata), String.valueOf(banding), benar ? "Ya" : "TIDAK");
                        out.println(baris);
                        System.out.println(baris.replace(';', '\t'));
                    }
                }
            }
        }
    }

    static void eksperimenSearching(int[] data) throws IOException {
        try (PrintWriter out = new PrintWriter("hasil/tabel_searching.csv")) {
            out.println("Algoritma;Ukuran;Posisi target;Target;Rata-rata waktu (ns);Perbandingan;Hasil benar");
            System.out.println("\n=== EKSPERIMEN SEARCHING ===");
            for (int n : Config.UKURAN) {
                int[] terurut = kondisiData(Arrays.copyOf(data, n), "Ascending");
                int[] target = {terurut[0], terurut[n / 2], terurut[n - 1], terurut[0] - 1};
                for (int a = 0; a < SEARCHING.size(); a++) {
                    for (int p = 0; p < POSISI.length; p++) {
                        SEARCHING.get(a).cari(terurut, target[p]);         // pemanasan
                        long total = 0, banding = 0;
                        boolean benar = true;
                        for (int r = 0; r < Config.PENGULANGAN; r++) {
                            Counter.reset();
                            long t0 = System.nanoTime();
                            int idx = SEARCHING.get(a).cari(terurut, target[p]);
                            long t1 = System.nanoTime();
                            total += t1 - t0;
                            banding = Counter.perbandingan;
                            boolean seharusnyaAda = p != 3;
                            if (seharusnyaAda ? (idx < 0 || terurut[idx] != target[p]) : idx != -1) benar = false;
                        }
                        long rata = total / Config.PENGULANGAN;
                        String baris = String.join(";", Config.NAMA_SEARCHING[a], String.valueOf(n),
                                POSISI[p], String.valueOf(target[p]), String.valueOf(rata),
                                String.valueOf(banding), benar ? "Ya" : "TIDAK");
                        out.println(baris);
                        System.out.println(baris.replace(';', '\t'));
                    }
                }
            }
        }
    }
}