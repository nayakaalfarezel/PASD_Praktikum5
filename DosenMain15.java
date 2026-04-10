import java.util.Scanner;

public class DosenMain15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataDosen15 list = new DataDosen15();
        int pilihan;

        do {
            System.out.println("\n=== MENU DATA DOSEN ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampil Data");
            System.out.println("3. Sorting ASC (Bubble Sort)");
            System.out.println("4. Sorting DSC (Selection Sort)");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Kode Dosen : ");
                    String kd = sc.nextLine();
                    System.out.print("Nama Dosen : ");
                    String nm = sc.nextLine();
                    System.out.print("Jenis Kelamin (true=Laki, false=Perempuan): ");
                    boolean jk = sc.nextBoolean();
                    System.out.print("Usia Dosen : ");
                    int usia = sc.nextInt();
                    sc.nextLine();
                    Dosen15 d = new Dosen15(kd, nm, jk, usia);
                    list.tambah(d);
                    break;
                case 2:
                    System.out.println("Data Dosen:");
                    list.tampil();
                    break;
                case 3:
                    list.sortingASC();
                    System.out.println("Data Dosen setelah Sorting ASC (Bubble Sort):");
                    list.tampil();
                    break;
                case 4:
                    list.sortingDSC();
                    System.out.println("Data Dosen setelah Sorting DSC (Selection Sort):");
                    list.tampil();
                    break;
                case 5:
                    System.out.println("Keluar program...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);
    }
}
