# Tugas Besar Algoritma dan Pemrograman — Sorting & Searching

## Kelompok
| No | Nama | NIM | Bagian |
|----|------|-----|--------|
| 1 | | | |
| 2 | | | |
| 3 | | | |

## Pembagian Acak Kelompok
- **Studi kasus**: _isi_ (atribut: _isi_)
- **Sorting**: _algoritma 1_, _algoritma 2_
- **Searching**: _algoritma 1_, _algoritma 2_

## Struktur Folder
```
src/       Kode sumber Java
hasil/     Tabel hasil eksperimen (CSV) dan grafik
laporan/   Laporan akhir
demo/      Link video demonstrasi
```

## Cara Menjalankan
Butuh JDK 17 atau lebih baru.
```
cd src
javac *.java
java Main
```
Atau di IntelliJ: tandai `src` sebagai Sources Root, lalu jalankan `Main`.
Menu 4 menjalankan seluruh eksperimen dan menulis `hasil/tabel_sorting.csv`
dan `hasil/tabel_searching.csv` (pemisah `;`, buka langsung di Excel).

## Pengaturan
Semua pengaturan ada di `src/Config.java` (studi kasus, seed 42, ukuran data, jumlah pengulangan, nama algoritma).

## Definisi Penghitung Perbandingan
- Sorting: setiap perbandingan dua elemen dihitung 1, baik terjadi pertukaran maupun tidak.
- Searching: setiap pemeriksaan elemen array terhadap target dihitung 1 (perbandingan tiga arah pada elemen yang sama = 1).

## Hasil dan Kesimpulan
_Isi ringkasan setelah eksperimen selesai._

## Video Demo
Lihat `demo/link_video.md`.
