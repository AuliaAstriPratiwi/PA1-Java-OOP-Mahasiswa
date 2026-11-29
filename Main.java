import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Membuat array berisi 5 objek Mahasiswa (Soal 1)
        Mahasiswa[] daftar = new Mahasiswa[5];
        daftar[0] = new Mahasiswa("Aulia Astri Pratiwi", "2902850336", "Sistem Informasi", 3.85);
        daftar[1] = new Mahasiswa("Budi Santoso", "2902850337", "Sistem Informasi", 3.60);
        daftar[2] = new Mahasiswa("Citra Lestari", "2902850338", "Sistem Informasi", 3.20);
        daftar[3] = new Mahasiswa("Dedi Kurniawan", "2902850339", "Sistem Informasi", 2.80);
        daftar[4] = new Mahasiswa("Eka Putri", "2902850340", "Sistem Informasi", 3.95);

        // Menampilkan semua data mahasiswa dengan loop
        System.out.println("=== DATA AWAL MAHASISWA ===");
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampilkanInfo();
        }

        // Update IPK menggunakan input user (Soal 2)
        System.out.print("Masukkan IPK baru untuk " + "Dedi Kurniawan: ");
        double ipkBaru = input.nextDouble();
        daftar[3].updateIpk(ipkBaru);

        // Menampilkan data setelah update
        System.out.println("\n=== DATA SETELAH UPDATE IPK ===");
        daftar[3].tampilkanInfo();

        input.close();
    }
}