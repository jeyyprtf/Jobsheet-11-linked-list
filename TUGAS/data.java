package TUGAS;

public class data {
    String nim, nama, kelas;

    data() {}
    data(String nim, String nama, String kelas) {
        this.nim = nim;
        this.nama = nama;
        this.kelas = kelas;
    }

    void print() {
        System.out.println("nim : " + nim + "\nnama : " + nama + "\nkelas : " + kelas);
    }
}
