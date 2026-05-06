public class AntrianLayanan27 {
      NodeAntrian27 front, rear;
    int size = 0;
    int max = 10;

    public boolean isEmpty() {
        return front == null;
    }
    public boolean isFull() {
        return size == max;
    }
    public void clear() {
        front = rear = null;
        size = 0;
        System.out.println("Antrian dikosongkan");
    }
    public void tambahAntrian(MahasiswaAntrian27 mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh!");
            return;
        }
        NodeAntrian27 baru = new NodeAntrian27(mhs);
        if (isEmpty()) {
            front = rear = baru;
        } else {
            rear.next = baru;
            rear = baru;
        }
        size++;
    }
    public void panggilAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
            return;
        }
        System.out.println("Memanggil:");
        front.data.tampil();
        front = front.next;
        size--;
    }
    public void lihatDepan() {
        if (!isEmpty()) {
            System.out.print("Antrian terdepan: ");
            front.data.tampil();
        }
    }
    public void lihatBelakang() {
        if (!isEmpty()) {
            System.out.print("Antrian terakhir: ");
            rear.data.tampil();
        }
    }
    public void jumlahAntrian() {
        System.out.println("Jumlah antrian: " + size);
    }
    public void tampilAntrian() {
        NodeAntrian27 temp = front;
        while (temp != null) {
            temp.data.tampil();
            temp = temp.next;
        }
    }
}
