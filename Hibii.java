import java.util.Scanner;

public class Hibii {
    // Array 2D untuk papan visual (radar) dan lokasi kapal rahasia
    static char[][] papan = new char[4][4];
    static boolean[][] lokasiKapal = new boolean[4][4];
    static int sisaKapal = 3;
    static int sisaRudal = 6; // Jumlah nyawa/kesempatan menembak
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // 1. Persiapan awal game
        inisialisasiPapan();
        tempatkanKapalAcak();

        System.out.println("=== WELCOME TO BATTLESHIP MINI ===");
        System.out.println("Misi Captain: Hancurkan 3 kapal musuh di koordinat radar!");

        // 2. Loop Utama Game (Akan berjalan selama peluru dan kapal masih ada)
        while (sisaKapal > 0 && sisaRudal > 0) {
            tampilkanPapan();
            System.out.println("Sisa Rudal: " + sisaRudal + " | Sisa Kapal Musuh: " + sisaKapal);

            System.out.print("Masukkan Koordinat Baris (0-3): ");
            int baris = input.nextInt();
            System.out.print("Masukkan Koordinat Kolom (0-3): ");
            int kolom = input.nextInt();

            // Validasi input agar tidak error jika user salah ketik angka di luar 0-3
            if (baris < 0 || baris > 3 || kolom < 0 || kolom > 3) {
                System.out.println("Koordinat di luar jangkauan radar! Coba lagi.");
                continue;
            }

            // Eksekusi tembakan
            tembakKoordinat(baris, kolom);
        }

        // 3. Penentuan Akhir Game (Selesai Loop)
        tampilkanPapan();
        if (sisaKapal == 0) {
            System.out.println("\nVICTORY! Semua kapal musuh berhasil ditenggelamkan!");
        } else {
            System.out.println("\nGAME OVER! Rudal habis. Anda gagal dalam misi.");
        }
    }

    // Method untuk mengisi semua kotak papan dengan simbol air '~'
    public static void inisialisasiPapan() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++)
                papan[i][j] = '~';
        }
    }

    // Method untuk menyembunyikan 3 kapal secara acak (Array 2D bertipe boolean)
    public static void tempatkanKapalAcak() {
        int ditempatkan = 0;
        while (ditempatkan < sisaKapal) {
            int b = (int) (Math.random() * 4);
            int k = (int) (Math.random() * 4);
            if (!lokasiKapal[b][k]) {
                lokasiKapal[b][k] = true;
                ditempatkan++;
            }
        }
    }

    // Method untuk menampilkan radar bentuk matriks ke layar console
    public static void tampilkanPapan() {
        System.out.println("\n  0 1 2 3");
        for (int i = 0; i < 4; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 4; j++) {
                System.out.print(papan[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Method Logika Tembakan
    public static void tembakKoordinat(int b, int k) {
        if (papan[b][k] != '~') {
            System.out.println("Koordinat tersebut sudah pernah ditembak!");
            return;
        }

        sisaRudal--; // Setiap menembak, peluru berkurang 1

        if (lokasiKapal[b][k]) {
            System.out.println("KABOOM! Tembakan MENGENAI kapal musuh!");
            papan[b][k] = 'X'; // 'X' menandakan kapal hancur (Hit)
            sisaKapal--;
        } else {
            System.out.println("Zonk... Tembakan MELESET di lautan kosong.");
            papan[b][k] = 'O'; // 'O' menandakan meleset (Miss)
        }
    }
}