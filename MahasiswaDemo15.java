import java.util.Scanner;

public class MahasiswaDemo15 {
    public static void main(String[] args) {
        MahasiswaBerprestasi15 list = new MahasiswaBerprestasi15();
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumMhs = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < jumMhs; i++) {
            System.out.println("Masukkan Data Mahasiswa ke-" + (i + 1));
            System.out.print("NIM : ");
            String nim = sc.nextLine();
            System.out.print("Nama : ");
            String nama = sc.nextLine();
            System.out.print("Kelas : ");
            String kelas = sc.nextLine();
            System.out.print("IPK : ");
            String ip = sc.nextLine();
            Double ipk = Double.parseDouble(ip);

            list.tambah(new Mahasiswa15(nim, nama, kelas, ipk));
        }

        list.tampil();

        // pencarian sequential
        System.out.println("--------------------------------------------");
        System.out.println("Pencarian data Sequential");
        System.out.println("--------------------------------------------");
        System.out.print("Masukkan IPK mahasiswa yang dicari: ");
        String ipkStr = sc.nextLine();
        double cari = Double.parseDouble(ipkStr);

        System.out.println("Menggunakan sequential searching");
        int posisi = list.sequentialSearching(cari);
        list.tampilPosisi(cari, posisi);
        list.tampilDataSearch(cari, posisi);

        // pencarian binary
        System.out.println("--------------------------------------------");
        System.out.println("Pencarian data Binary");
        System.out.println("--------------------------------------------");
        System.out.print("Masukkan IPK mahasiswa yang dicari: ");
        String ipkStr2 = sc.nextLine();
        double cari2 = Double.parseDouble(ipkStr2);

        list.bubbleSort(); // urutkan dulu sebelum binary search
        System.out.println("Menggunakan binary searching");
        int posisi2 = list.findBinarySearch(cari2, 0, jumMhs - 1);
        list.tampilPosisi(cari2, posisi2);
        list.tampilDataSearch(cari2, posisi2);
    }
}
