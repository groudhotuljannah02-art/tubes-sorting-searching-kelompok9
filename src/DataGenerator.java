import java.util.Random;

public class DataGenerator {

    private static final String[] NAMA = {
            "Manajemen Mahasiswa", "Perpustakaan", "Antrean Pasien",
            "Tiket Transportasi", "Reservasi Hotel", "Toko Online"};
    private static final String[] ATRIBUT = {
            "IPK x 100", "Tahun Terbit", "Nomor Antrean",
            "Harga Tiket", "Total Harga", "Harga Produk"};
    private static final int[] MIN = {0, 1990, 1, 50000, 200000, 5000};
    private static final int[] MAX = {400, 2026, 10000, 2000000, 5000000, 20000000};

    public static String namaKasus(int studiKasus) { return NAMA[studiKasus - 1]; }
    public static String atribut(int studiKasus)   { return ATRIBUT[studiKasus - 1]; }

    public static int[] generate(int studiKasus, int jumlahData, long seed) {
        if (studiKasus < 1 || studiKasus > 6) {
            throw new IllegalArgumentException("Studi kasus tidak valid (1-6).");
        }
        int min = MIN[studiKasus - 1];
        int max = MAX[studiKasus - 1];
        Random rand = new Random(seed);
        int[] data = new int[jumlahData];
        for (int i = 0; i < jumlahData; i++) {
            data[i] = min + rand.nextInt(max - min + 1);
        }
        return data;
    }

    public static void main(String[] args) {
        int[] data = generate(Config.STUDI_KASUS, Config.JUMLAH_DATA, Config.SEED);
        System.out.println("STUDI KASUS: " + namaKasus(Config.STUDI_KASUS));
        System.out.println("Atribut: " + atribut(Config.STUDI_KASUS));
        System.out.println("Jumlah data: " + data.length);
        System.out.println("\n20 data pertama:");
        for (int i = 0; i < 20; i++) System.out.print(data[i] + " ");
        int min = data[0], max = data[0];
        for (int v : data) { if (v < min) min = v; if (v > max) max = v; }
        System.out.println("\nNilai minimum: " + min);
        System.out.println("Nilai maksimum: " + max);
    }
}
