package TUGAS;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;
        queue q = new queue();

        do {
            System.out.println("MENU ANTRIAN");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Cek antrian kosong");
            System.out.println("3. Cek antrian penuh");
            System.out.println("4. Mengosongkan antrian");
            System.out.println("5. Memanggil antrian");
            System.out.println("6. Menampilkan jumlah antrian");
            System.out.println("7. Menampilkan antrian terdepan dan terakhir");
            System.out.println("0. Keluar");
            System.out.println("==============================================");
            System.out.print("Masukkan pilihan : ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("Masukkan Data Mahasiswa");
                    System.out.print("NIM: ");
                    String nim = input.nextLine();
                    System.out.print("Nama: ");
                    String nama = input.nextLine();
                    System.out.print("Kelas: ");
                    String kelas = input.nextLine();

                    q.enqueue(new data(nim, nama, kelas));
                    System.out.println("Data berhasil ditambahkan\n");
                    break;
                case 2:
                    // cek antrian kosong
                    q.isKosong();
                    System.out.println("");
                    break;
                case 3:
                    // cek antrian penuh
                    q.isPenuh();
                    System.out.println("");
                    break;
                case 4:
                    // mengosongkan antrian
                    q.clear();
                    System.out.println("");
                    break;
                case 5:
                    // memanggil antrian
                    q.dequeue();
                    System.out.println("Data berhasil dihapus\n");
                    break;
                case 6:
                    // menampilkan jumlah antrian
                    q.size();
                    System.out.println("");
                    break;
                case 7:
                    // menampilkan antrian terdepan dan terakhir
                    if (!q.isEmpty()) {
                        System.out.println("Antrian terdepan : " + q.head.data.nim + " " + q.head.data.nama + " "
                                + q.head.data.kelas);
                        System.out.println("Antrian terakhir : " + q.tail.data.nim + " " + q.tail.data.nama + " "
                                + q.tail.data.kelas);
                    } else {
                        System.out.println("Antrian kosong");
                    }
                    System.out.println("");
                    break;
                case 0:
                    System.out.println("Terima kasih");
                    break;
                default:
                    System.out.println("Pilihan tidak ada");
                    System.out.println("");
                    break;
            }

        } while (pilihan != 0);
        input.close();
    }
}
