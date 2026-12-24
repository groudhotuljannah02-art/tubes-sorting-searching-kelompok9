import java.util.Arrays;
import java.util.Scanner;

public class Main {

    static int[] data;

    public static void main(String[] args) throws Exception {

        data = Experiment.buatData();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== TUGAS BESAR SORTING & SEARCHING =====");
            System.out.println("Studi kasus: Antrean Pasien (Nomor Antrean)");
            System.out.println("1. Info data (hasil Data Generator)");
            System.out.println("2. Demo sorting");
            System.out.println("3. Demo searching");
            System.out.println("4. Jalankan seluruh eksperimen (simpan ke CSV)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            String pilih = sc.nextLine().trim();
            switch (pilih) {
                case "1": DataGenerator.main(new String[0]); break;
                case "2": demoSorting(sc); break;
                case "3": demoSearching(sc); break;
                case "4": Experiment.jalankan(); break;
                case "0": return;
                default: System.out.println("Pilihan tidak valid.");
            }
        }
    }

    static void tampilSebagian(String label, int[] a) {
        StringBuilder sb = new StringBuilder(label);
        for (int i = 0; i < Math.min(20, a.length); i++) sb.append(a[i]).append(' ');
        if (a.length > 20) sb.append("... (dari ").append(a.length).append(" data)");
        System.out.println(sb);
    }

    static boolean ukuranValid(int n) {
        for (int u : Config.UKURAN) if (u == n) return true;
        return false;
    }

    static void demoSorting(Scanner sc) {
        System.out.println("1. " + Config.NAMA_SORTING[0]);
        System.out.println("2. " + Config.NAMA_SORTING[1]);
        System.out.print("Pilih algoritma (1/2): ");
        int a;
        int n;
        try {
            a = Integer.parseInt(sc.nextLine().trim()) - 1;
            if (a < 0 || a >= Experiment.SORTING.size()) { System.out.println("Pilihan algoritma tidak valid."); return; }
            System.out.print("Ukuran data (100/1000/5000/10000): ");
            n = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Input harus berupa angka.");
            return;
        }
        if (!ukuranValid(n)) { System.out.println("Ukuran harus 100, 1000, 5000, atau 10000."); return; }

        int[] arr = Arrays.copyOf(data, n);
        tampilSebagian("Sebelum: ", arr);
        Counter.reset();
        long t0 = System.nanoTime();
        Experiment.SORTING.get(a).accept(arr);
        long t1 = System.nanoTime();
        tampilSebagian("Sesudah: ", arr);
        System.out.println("Terurut benar : " + (Experiment.terurut(arr) ? "Ya" : "TIDAK"));
        System.out.println("Perbandingan  : " + Counter.perbandingan);
        System.out.println("Waktu         : " + (t1 - t0) + " ns");
    }

    static void demoSearching(Scanner sc) {
        int[] terurut = data.clone();
        Arrays.sort(terurut);   // prasyarat Interpolation/Fibonacci: data ascending
        System.out.print("Masukkan nilai target: ");
        int target;
        try {
            target = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Input harus berupa angka.");
            return;
        }
        for (int a = 0; a < Experiment.SEARCHING.size(); a++) {
            Counter.reset();
            long t0 = System.nanoTime();
            int idx = Experiment.SEARCHING.get(a).cari(terurut, target);
            long t1 = System.nanoTime();
            System.out.println("\n" + Config.NAMA_SEARCHING[a]);
            if (idx >= 0) System.out.println("  Ditemukan di indeks " + idx);
            else System.out.println("  Target " + target + " tidak ditemukan.");
            System.out.println("  Perbandingan: " + Counter.perbandingan);
            System.out.println("  Waktu       : " + (t1 - t0) + " ns");
        }
    }
}