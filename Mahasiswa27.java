
public class Mahasiswa27 {

    String nim;
    String nama;
    String kelas;
    double ipk;

    public Mahasiswa27() {
    }

    public Mahasiswa27(String nm, String name, String kls, double ip) {
        nim = nm;
        nama = name;
        kelas = kls;
        ipk = ip;
    }

    public void tampilInformasi() {
        System.out.println(
                "Nama : " + nama + "  |  "
                + "NIM : " + nim + "  |  "
                + "Kelas : " + kelas + "  |  "
                + "IPK : " + ipk
        );
    }
}
