 import java.util.Locale;

public class Mahasiswa {

    // Atribut dibuat private (enkapsulasi)
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // Constructor: menginisialisasi data mahasiswa
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Getter
    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getJurusan() { return jurusan; }
    public double getIpk() { return ipk; }

    // Setter IPK (validasi: IPK harus 0.00 - 4.00)
    public void setIpk(double ipk) {
        if (ipk >= 0.0 && ipk <= 4.0) {
            this.ipk = ipk;
        } else {
            System.out.println("IPK tidak valid! Harus antara 0.00 - 4.00");
        }
    }

    // Method untuk menampilkan data mahasiswa
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.println(String.format(Locale.US, "IPK: %.2f", ipk));
    }

    // Method untuk menampilkan status kelulusan
    public void cekKelulusan() {
        if (ipk >= 3.00) {
            System.out.println("Status: Lulus");
        } else {
            System.out.println("Status: Belum Lulus");
        }
    }

    // Method untuk memperbarui IPK mahasiswa
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
    }

    // Method untuk menentukan dan menampilkan predikat akademik
    public void hitungPredikat() {
        String predikat;
        if (ipk >= 3.75) {
            predikat = "Dengan Pujian";
        } else if (ipk >= 3.50) {
            predikat = "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            predikat = "Memuaskan";
        } else {
            predikat = "Perlu Perbaikan";
        }
        System.out.println("Predikat: " + predikat);
    }
}