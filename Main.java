 import java.util.Scanner;

public class Main {

    // Menampilkan data lengkap: info, status, dan predikat
    static void tampilkanLengkap(Mahasiswa m) {
        System.out.println("=== Data Mahasiswa ===");
        m.tampilkanInfo();
        m.cekKelulusan();
        m.hitungPredikat();
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Menyimpan 5 objek Mahasiswa ke dalam array
        Mahasiswa[] daftar = new Mahasiswa[5];

        daftar[0] = new Mahasiswa("Andi Pratama", "2440001",
                "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi Santoso", "2440002",
                "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Citra Lestari", "2440003",
                "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004",
                "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Bulan Suci", "2440005",
                "Akuntansi", 3.20);

        // Menampilkan seluruh data beserta status dan predikat
        for (int i = 0; i < daftar.length; i++) {
            tampilkanLengkap(daftar[i]);
        }

        // Update IPK berdasarkan NIM yang diinput pengguna
        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimCari = input.nextLine().trim();

        Mahasiswa target = null;

        for (int i = 0; i < daftar.length; i++) {
            if (daftar[i].getNim().equals(nimCari)) {
                target = daftar[i];
                break;
            }
        }

        if (target == null) {
            System.out.println("Mahasiswa dengan NIM " + nimCari
                    + " tidak ditemukan.");
        } else {
            double ipkBaru = -1;
            boolean valid = false;

            while (!valid) {
                System.out.print("Masukkan IPK baru: ");
                try {
                    String teks = input.nextLine().trim().replace(',', '.');
                    ipkBaru = Double.parseDouble(teks);
                    valid = true;
                } catch (NumberFormatException e) {
                    System.out.println("Input harus berupa angka!");
                }
            }

            target.updateIpk(ipkBaru);
            System.out.println("Data berhasil diperbarui!");
            System.out.println();
            tampilkanLengkap(target);
        }

        input.close();
    }
}