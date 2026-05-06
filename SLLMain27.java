
import java.util.Scanner;

public class SLLMain27 {

    public static void main(String[] args) {

        SingleLinkedList27 sll = new SingleLinkedList27();
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah mahasiswa: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nData Mahasiswa ke-" + (i + 1));

            System.out.print("NIM   : ");
            String nim = sc.nextLine();
            System.out.print("Nama  : ");
            String nama = sc.nextLine();
            System.out.print("Kelas : ");
            String kelas = sc.nextLine();
            System.out.print("IPK   : ");
            double ipk = sc.nextDouble();
            sc.nextLine();

            Mahasiswa27 mhs = new Mahasiswa27(nim, nama, kelas, ipk);
            sll.addLast(mhs);
        }

        System.out.println("\nIsi Linked List dari Keyboard");
        sll.print();
        Mahasiswa27 mhs1 = new Mahasiswa27("111", "Dirga", "4D", 3.6);
        Mahasiswa27 mhs2 = new Mahasiswa27("112", "Cintia", "3C", 3.5);
        Mahasiswa27 mhs3 = new Mahasiswa27("113", "Bimon", "2B", 3.8);
        Mahasiswa27 mhs4 = new Mahasiswa27("114", "Alvaro", "1A", 4.0);

        System.out.println("Add First");
        sll.addFirst(mhs1);
        sll.print();

        System.out.println("Add Last");
        sll.addLast(mhs2);
        sll.print();

        System.out.println("Insert After");
        sll.insertAfter("111", mhs3);
        sll.print();

        System.out.println("Insert At Index 2");
        sll.insertAt(2, mhs4);
        sll.print();

        System.out.println("data index 1 : ");
        sll.getData(1);

        System.out.println("data mahasiswa an Bimon berada pada index : " + sll.indexOf("bimon"));
        System.out.println();

        sll.removeFirst();
        sll.removeLast();
        sll.print();

        sll.removeAt(0);
        sll.print();

    }
}
