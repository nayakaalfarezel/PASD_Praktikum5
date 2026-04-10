public class SortingMain15 {
    public static void main(String[] args) {

        int a[] = {20, 10, 2, 7, 12};
        int b[] = {30,20,2,8,14};
        int c[] = {40,10,4,9,3};
        Sorting15 dataurut1 = new Sorting15(a, a.length);
        Sorting15 dataurut2 = new Sorting15(b, b.length);
        Sorting15 dataurut3 = new Sorting15(c, c.length);

        System.out.println("Data awal 1:");
        dataurut1.tampil();

        System.out.println("Data awal 2:");
        dataurut2.tampil();

        System.out.println("Data awal 3:");
        dataurut3.tampil();

        dataurut1.bubbleSort();
        dataurut2.selectionSort();
        dataurut3.insertionSort();

        System.out.println("Data setelah diurutkan dengan bubble sort:");
        dataurut1.tampil();
        System.out.println("Data setelah diurutkan dengan selection sort:");
        dataurut2.tampil();
        System.out.println("Data setelah diurutkan dengan insertion sort:");
        dataurut3.tampil();

    }
}