import java.util.Scanner;
public class LayananSIAKAD27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianLayanan27 antri = new AntrianLayanan27();
        int pilih;
        do {
            System.out.println("\n=== ANTRIAN LAYANAN KEMAHASISWAAN ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Panggil Antrian");
            System.out.println("3. Lihat Depan");
            System.out.println("4. Lihat Belakang");
            System.out.println("5. Jumlah Antrian");
            System.out.println("6. Tampilkan Semua");
            System.out.println("7. Kosongkan Antrian");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine();
            switch (pilih) {
                case 1:
                    System.out.print("NIM: ");
                    String nim = sc.nextLine();
                    System.out.print("Nama: ");
                    String nama = sc.nextLine();
                    System.out.print("Keperluan: ");
                    String kep = sc.nextLine();
                    antri.tambahAntrian(new MahasiswaAntrian27(nim,nama,kep));
                    break;
                case 2: antri.panggilAntrian(); break;
                case 3: antri.lihatDepan(); break;
                case 4: antri.lihatBelakang(); break;
                case 5: antri.jumlahAntrian(); break;
                case 6: antri.tampilAntrian(); break;
                case 7: antri.clear(); break;
            }
        } while (pilih != 0);
    }
}
